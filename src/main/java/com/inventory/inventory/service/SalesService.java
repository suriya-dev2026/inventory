package com.inventory.inventory.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.Dto.DailySalesDto;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Sales;
import com.inventory.inventory.model.SalesItem;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.SalesItemRepository;
import com.inventory.inventory.repository.SalesRepository;
import com.inventory.inventory.request.SalesItemRequest;
import com.inventory.inventory.request.SalesRequest;
import com.inventory.inventory.utility.AppUtility;
import jakarta.transaction.Transactional;

@Service
public class SalesService {

    @Autowired
    private SalesRepository salesRepository;

    @Autowired
    private SalesItemRepository salesItemRepository;

    @Autowired
    private SalesItemService salesItemService;

    @Autowired
    private ActivityLogService activityLogService;

    public List<Sales> getAllSales(){
        return salesRepository.findAll();
    }

    public Sales getSalesById(Integer id){
        return salesRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("sales id " + id + " is not found"));
    }
    
    @Transactional
    public Map<String,Object> addSales(SalesRequest salesRequest) throws Exception{
        Sales sales = new Sales();
        Map<String, Object> counterSales = new HashMap<>();
        List<SalesItem> counterSalesItem = new ArrayList<>();
        sales.setCounterId(salesRequest.getCounterId());
        sales.setSalesType(salesRequest.getSalesType());
        sales.setSalesDate(LocalDate.now());
        // if(salesRequest.getSalesType().equalsIgnoreCase("online")){
        //     sales.setCustomerId(salesRequest.getCustomerId());
        // }
        // else        {
        //     sales.setCustomerId(null);
        // }
        sales.setCustomerId(salesRequest.getCustomerId());
        String billNo = generateBillNo(sales.getSalesType());
        sales.setBillNo(billNo);
        Sales newSales = salesRepository.save(sales);
        counterSales.put("sales",newSales);
        List<SalesItemRequest> salesItems = salesRequest.getSalesItems();
        Double netAmount = 0.0;
        if(salesItems != null)
        {
            for(SalesItemRequest salesItem: salesItems){ 
                SalesItem newSalesItem = salesItemService.addSalesItem(salesItem, newSales.getId());
                netAmount+= newSalesItem.getTotalPrice();
                counterSalesItem.add(newSalesItem);
            }
        }
        newSales.setNetAmount(netAmount);
        Sales savedSales = salesRepository.save(newSales);
        User user = AppUtility.getLoggedUser();
        String addJsonSales = addSales(savedSales);
        activityLogService.addActivityLog(user.getId(), "Sales", "insert", null, addJsonSales);
        counterSales.put("salesItems", counterSalesItem);
        return counterSales;
    }

    @Transactional
    public Map<String,Object> updateSales(SalesRequest salesRequest) throws Exception{
        Map<String, Object> counterSales = new HashMap<>();
        Sales sales = salesRepository.findById(salesRequest.getId()).orElseThrow(() -> new RecordNotFoundException("sales id " + salesRequest.getId() + " is not found"));
        String existingJsonSales = addSales(sales);
        salesItemRepository.deleteBySalesId(salesRequest.getId());
        List<SalesItem> counterSaleItem = new ArrayList<>();
        Double netAmount = 0.0;
        List<SalesItemRequest> salesItemRequests = salesRequest.getSalesItems();
        if(salesItemRequests != null){
            for(SalesItemRequest salesItemRequest : salesItemRequests){
                SalesItem salesItem =salesItemService.addSalesItem(salesItemRequest, salesRequest.getId());
                netAmount += salesItem.getTotalPrice();
                counterSaleItem.add(salesItem);
            }
        }
            
        sales.setNetAmount(netAmount);
        sales.setCounterId(salesRequest.getCounterId());
        sales.setSalesType(salesRequest.getSalesType());
        if(salesRequest.getSalesType().equalsIgnoreCase("online")){
            sales.setCustomerId(salesRequest.getCustomerId());
        }
        else
        {
            sales.setCustomerId(null);
        }
        Sales updatedSales = salesRepository.save(sales);
        User user = AppUtility.getLoggedUser();
        String updatedJsonSales = addSales(updatedSales);
        activityLogService.addActivityLog(user.getId(), "Sales", "updated", existingJsonSales, updatedJsonSales);
        counterSales.put("sales", sales);
        counterSales.put("salesItems",counterSaleItem);
        return counterSales;
    }

    @Transactional
    public Map<String,Object> editSales(Integer id,SalesRequest salesRequest) throws Exception{
        SalesItem salesItem = salesItemRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("sales id " + id + " is not found"));
        if(salesItem != null){
            salesItemRepository.deleteBySalesId(id);
        }
        
        salesRepository.deleteById(id);
        return addSales(salesRequest);
    }
     // SalesItem salesItem = salesItemRepository.findById(salesId).orElseThrow(() -> new RecordNotFoundException("sales items sales id " + salesId + " is not found"));
        // salesItemRepository.deleteBySalesId(salesId);
    //     Sales sales = salesRepository.findById(salesId).orElseThrow(() -> new RecordNotFoundException("sales id " + salesId + " is not found"));
    //     salesRepository.deleteById(salesId);
    //    return addSales(salesRequest);

    public Sales deleteSalesById(Integer id){
        Sales sales = salesRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("sales id " + id + " is not found"));
        sales.setStatus(AppConstants.INACTIVE);
        return salesRepository.save(sales);
    }

    public List<Sales> getLastWeekSales(){
        return salesRepository.findLastWeekSales();
    }

    public List<Sales> getWeeklySalesList(){
        Date firstDayOfWeek = AppUtility.firstDayOfWeek(0);
        Date lastDayOfWeek  = AppUtility.firstDayOfWeek(6);
        return salesRepository.getWeeklySalesList(firstDayOfWeek, lastDayOfWeek);
    }

    public String generateBillNo(String salesType){
        String prefix = salesType.equalsIgnoreCase("ONLINE") ? "ONL":"OFF";
        int year = LocalDate.now().getYear();
        List<String> billList = salesRepository.findLastBillNo(salesType);
        if(billList.isEmpty()){
            return prefix + "-" + year+ "-0001";   
        }
        String lastBillNo = billList.get(0); // OFF-2025-0009 get(0) means give first element in the list
        //lastIndexOf(-) this finds the position of the last hyphen
        //the string starting from index 9 till the end
        String lastNumber = lastBillNo.substring(lastBillNo.lastIndexOf("-")+1);
        // conver string to integer
        int newNumber = Integer.parseInt(lastNumber)+1;
        //convert back to string with format
        //convert number to a 4 digit string and fill with leading zeros if needed
        return prefix + "-" + year + "-"+String.format("%04d", newNumber);
    }

    public List<DailySalesDto> dailySalesReport(LocalDate date){
        return salesRepository.getDailySalesReport(date);
    }

    private String addSales(Sales savedSales){
        return "{"
            + "\"Id\":\"" + savedSales.getId()+ "\","
            + "\"billNo\":\"" + savedSales.getBillNo() + "\","
            + "\"counterId\":\"" + savedSales.getCounterId() + "\","
            + "\"customerId\":\"" + savedSales.getCustomerId() + "\","
            + "\"salesType\":\"" + savedSales.getSalesType() + "\","
            + "\"salesDate\":\"" + savedSales.getSalesDate() + "\","
            + "\"netAmount\":\"" + savedSales.getNetAmount() + "\""
            + "}";
    }

}
