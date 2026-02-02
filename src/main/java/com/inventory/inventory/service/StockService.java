package com.inventory.inventory.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Stock;
import com.inventory.inventory.model.User;
import com.inventory.inventory.pojo.LowStockDto;
import com.inventory.inventory.pojo.StockDto;
import com.inventory.inventory.repository.StockRepository;
import com.inventory.inventory.request.StockRequest;
import com.inventory.inventory.utility.AppUtility;

@Service
public class StockService {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private ActivityLogService activityLogService;

    public List<Stock> getAllStocks(){
        return stockRepository.findAll();
    }

    public Stock getStockById(Integer id){
        return stockRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("stock id " + id + " is not found"));
    }

    public Stock findStockByProductId(Integer productId){
        return stockRepository.findByProductId(productId).orElseThrow(() -> new RecordNotFoundException("product id " + productId + " is not found"));
    }
    
    public Stock addStock(Integer id) throws Exception{
        Stock stock = new Stock();
        stock.setProductId(id);
        stock.setAvailableQuantity(0);
        Stock addStock = stockRepository.save(stock);
        User user = AppUtility.getLoggedUser();
        String addJsonStock = addJsonStock(addStock);
        activityLogService.addActivityLog(user.getId(), "Stock", "insert", null, addJsonStock);
        return addStock;
    }

    public Stock updateStock(StockRequest stockRequest) throws Exception{
        Stock stock = stockRepository.findById(stockRequest.getId()).orElseThrow(() -> new RecordNotFoundException("stock id " + stockRequest.getId() + " is not found"));
        String existingStock = addJsonStock(stock);
        stock.setProductId(stockRequest.getProductId());
        stock.setAvailableQuantity(stockRequest.getAvailableQuantity());
        Stock updatedStock = stockRepository.save(stock);
        User user = AppUtility.getLoggedUser();
        String updatedJsonStock = addJsonStock(updatedStock);
        activityLogService.addActivityLog(user.getId(), "Stock", "update", existingStock, updatedJsonStock);
        return updatedStock;
    }

    public Stock deleteStockById(Integer id){
        Stock stock = stockRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("stock id " + id + " is not found"));
        stock.setStatus(AppConstants.INACTIVE);
        return stockRepository.save(stock);
    }

    public List<LowStockDto> checkLowStocks(){
        List<LowStockDto> lowStocks = stockRepository.checkLowStocks();
        return lowStocks;
    }

    public List<StockDto> getOutOfStockProductList(){
       return stockRepository.outOfStocksList();
    }

    private String addJsonStock(Stock savedStock){
         return "{"
            + "\"Id\":\"" + savedStock.getId()+ "\","
            + "\"productId\":\"" + savedStock.getProductId() + "\","
            + "\"availableQuantity\":\"" + savedStock.getAvailableQuantity() + "\""
            + "}";
    }
    
}
