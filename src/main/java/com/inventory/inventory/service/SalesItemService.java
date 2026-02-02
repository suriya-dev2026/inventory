package com.inventory.inventory.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.SalesItem;
import com.inventory.inventory.model.Stock;
import com.inventory.inventory.model.User;
import com.inventory.inventory.pojo.SalesItemPojo;
import com.inventory.inventory.repository.SalesItemRepository;
import com.inventory.inventory.repository.StockRepository;
import com.inventory.inventory.request.SalesItemRequest;
import com.inventory.inventory.utility.AppUtility;


@Service
public class SalesItemService {

    @Autowired
    private SalesItemRepository salesItemRepository;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private ActivityLogService activityLogService;

    public List<SalesItem> getAllSalesItems(){
        return salesItemRepository.findAll();
    }

    public SalesItem getSalesItemById(Integer id){
        return salesItemRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("sales item id " + id + " is not found"));
    }
    
   public SalesItem addSalesItem(SalesItemRequest salesItemRequest,Integer salesId) throws Exception{
        SalesItem salesItem = new SalesItem();
        salesItem.setSalesId(salesId);
        salesItem.setProductId(salesItemRequest.getProductId());
        salesItem.setQuantity(salesItemRequest.getQuantity());
        salesItem.setPrice(salesItemRequest.getPrice());
        salesItem.setDiscount(salesItemRequest.getDiscount());
        Double totalPrice = salesItemRequest.getQuantity() * salesItemRequest.getPrice();
        salesItem.setTotalPrice(totalPrice);
        SalesItem item = salesItemRepository.save(salesItem);
        User user = AppUtility.getLoggedUser();
        String addJsonSalesItem = addSalesItem(item);
        activityLogService.addActivityLog(user.getId(), "SalesItem", "insert", null, addJsonSalesItem);
        reduceStock(salesItemRequest.getProductId(), salesItem.getQuantity());
        return item;
   }

    private void reduceStock(Integer productId,Integer quantity) throws Exception{
        Stock stock = stockRepository.findByProductId(productId).orElseThrow(() -> new RecordNotFoundException("stock not found for this product id " + productId));
        if(stock.getAvailableQuantity() < quantity){ 
            throw new Exception("product id " +productId+ " is insufficient" );
        }
        Integer newQuantity = stock.getAvailableQuantity()-quantity;
        stock.setAvailableQuantity(newQuantity);
        stockRepository.save(stock);
    }

    // public SalesItem updateSales(SalesItemRequest salesItemRequest){
        // SalesItem salesItem = salesItemRepository.findById(salesItemRequest.getId()).orElseThrow(() -> new RecordNotFoundException("sales item id " + salesItemRequest.getId() + " is not found"));
        // salesItem.setSalesId(salesItemRequest.getSalesId());
        // salesItem.setProductId(salesItemRequest.getProductId());
        // salesItem.setQuantity(salesItemRequest.getQuantity());
        // salesItem.setPrice(salesItemRequest.getPrice());
        // salesItem.setDiscount(salesItemRequest.getDiscount());
        // salesItem.setTotalPrice(salesItemRequest.getTotalPrice());
        // return salesItemRepository.save(salesItem);
    // }

    public SalesItem deleteSalesItemById(Integer id){
        SalesItem salesItem = salesItemRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("sales item id " + id + " is not found"));
        salesItem.setStatus(AppConstants.INACTIVE);
        return salesItemRepository.save(salesItem);
    }

    public List<SalesItemPojo> getMaximumSaleItems(){
        return salesItemRepository.getMaximumSalesItem();
    }

    private String addSalesItem(SalesItem savedSalesItem){
        return "{"
            + "\"Id\":\"" + savedSalesItem.getId()+ "\","
            + "\"salesId\":\"" + savedSalesItem.getSalesId() + "\","
            + "\"productId\":\"" + savedSalesItem.getProductId() + "\","
            + "\"quantity\":\"" + savedSalesItem.getQuantity() + "\","
            + "\"price\":\"" + savedSalesItem.getPrice() + "\","
            + "\"discount\":\"" + savedSalesItem.getDiscount() + "\","
            + "\"totalPrice\":\"" + savedSalesItem.getTotalPrice() + "\""
            + "}";
    }

    
}
