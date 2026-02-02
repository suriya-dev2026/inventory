package com.inventory.inventory.service;

import java.util.List;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.ProductPriceHistory;
import com.inventory.inventory.repository.ProductPriceHistoryRepository;
import com.inventory.inventory.request.ProductPriceHistoryRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductPriceHistoryService {

    @Autowired
    private ProductPriceHistoryRepository productPriceHistoryRepository;

    public List<ProductPriceHistory> getAllProductPrices(){
        return productPriceHistoryRepository.findAll();
    }

    public ProductPriceHistory getProductPriceHistoryById(Integer id){
        return productPriceHistoryRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("ProductPriceHistory " + id + " is not found"));
    }

    public ProductPriceHistory 
    addProductPrice(Integer productId,Integer orderId,Integer userId,Double currentPrice,Double revisedPrice){
        ProductPriceHistory productPriceHistory = new ProductPriceHistory();
        productPriceHistory.setProductId(productId);
        productPriceHistory.setOrderId(orderId);
        productPriceHistory.setUserId(userId);
        productPriceHistory.setCurrentPrice(currentPrice);
        productPriceHistory.setRevisedPrice(revisedPrice);
        return productPriceHistoryRepository.save(productPriceHistory);
    }

    public ProductPriceHistory updateProductPrice(ProductPriceHistoryRequest productPriceHistoryRequest){
        ProductPriceHistory productPriceHistory = productPriceHistoryRepository.findById(productPriceHistoryRequest.getId()).orElseThrow(() -> new RecordNotFoundException("Id " +productPriceHistoryRequest.getId() + " is not found"));
        productPriceHistory.setProductId(productPriceHistoryRequest.getProductId());
        productPriceHistory.setUserId(productPriceHistoryRequest.getUserId());
        productPriceHistory.setCurrentPrice(productPriceHistoryRequest.getCurrentPrice());
        productPriceHistory.setRevisedPrice(productPriceHistoryRequest.getRevisedPrice());
        return productPriceHistoryRepository.save(productPriceHistory);
    }

    public ProductPriceHistory deleteByProductPriceHistoryId(Integer id){
        ProductPriceHistory productPriceHistory = productPriceHistoryRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("ProductPriceHistory " + id + " is not found"));
        productPriceHistory.setStatus((AppConstants.INACTIVE));
        return productPriceHistoryRepository.save(productPriceHistory);
    }
}
