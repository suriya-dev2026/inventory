package com.inventory.inventory.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.messages.ProductPriceHistoryMessage;
import com.inventory.inventory.model.ProductPriceHistory;
import com.inventory.inventory.request.ProductPriceHistoryRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.ProductPriceHistoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping(value = "productpricehistory")
public class ProductPriceHistoryController {

    @Autowired
    private ProductPriceHistoryService productPriceHistoryService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllProductPrices(){
        try{
            List<ProductPriceHistory> productPriceHistory = productPriceHistoryService.getAllProductPrices();
            if(productPriceHistory == null || productPriceHistory.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error", ProductPriceHistoryMessage.PRODUCT_PRICE_HISTORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", ProductPriceHistoryMessage.LOAD_PRODUCT_PRICES, 200);
            apiResponse.setData(productPriceHistory);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            ApiResponse apiErrorResponse = new ApiResponse("error", e.getMessage(), 500);
            return new ResponseEntity<>(apiErrorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getAllProductPricesById(@PathVariable Integer id){
        try{
            ProductPriceHistory productPriceHistory = productPriceHistoryService.getProductPriceHistoryById(id);
            if(productPriceHistory == null){
                ApiResponse errorResponse = new ApiResponse("error", ProductPriceHistoryMessage.PRODUCT_PRICE_HISTORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", ProductPriceHistoryMessage.LOAD_PRODUCT_PRICE, 200);
            apiResponse.setRequestInfo(apiResponse);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            ApiResponse apiErrorResponse = new ApiResponse("error", e.getMessage(), 500);
            return new ResponseEntity<>(apiErrorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    // @PostMapping("/add")
    // public ResponseEntity<ApiResponse> addProductPriceHistory(@Valid @RequestBody ProductPriceHistoryRequest productPriceHistoryRequest){
    //     try{
    //         ProductPriceHistory productPriceHistory = productPriceHistoryService.addProductPrice(null, null, null, null, null)
    //         if(productPriceHistory == null){
    //             ApiResponse errorResponse = new ApiResponse("error", ProductPriceHistoryMessage.PRODUCT_PRICE_HISTORY, 400);
    //             return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //         }
    //         ApiResponse apiResponse = new ApiResponse("success", ProductPriceHistoryMessage.ADD_PRODUCT_PRICE_HISTORY, 200);
    //         apiResponse.setRequestInfo(productPriceHistory);
    //         return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
    //     }
    //     catch(Exception e){
    //         ApiResponse apiErrorResponse = new ApiResponse("error", e.getMessage(), 500);
    //         return new ResponseEntity<>(apiErrorResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateProductPriceHistory(@Valid @RequestBody ProductPriceHistoryRequest productPriceHistoryRequest){
        try{
            ProductPriceHistory productPriceHistory = productPriceHistoryService.updateProductPrice(productPriceHistoryRequest);
            if(productPriceHistory == null){
                ApiResponse errorResponse = new ApiResponse("error", ProductPriceHistoryMessage.PRODUCT_PRICE_HISTORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", ProductPriceHistoryMessage.UPDATE_PRODUCT_PRICE_HISTORY, 200);
            apiResponse.setRequestInfo(productPriceHistory);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            ApiResponse apiErrorResponse = new ApiResponse("error", e.getMessage(), 500);
            return new ResponseEntity<>(apiErrorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteProductPriceHistoryById(@PathVariable Integer id){
        try{
            ProductPriceHistory productPriceHistory = productPriceHistoryService.deleteByProductPriceHistoryId(id);
            if(productPriceHistory == null){
                ApiResponse errorResponse = new ApiResponse("error", ProductPriceHistoryMessage.PRODUCT_PRICE_HISTORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", ProductPriceHistoryMessage.DELETE_PRODUCT_PRICE_HISTORY, 200);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            ApiResponse apiErrorResponse = new ApiResponse("error", e.getMessage(), 500);
            return new ResponseEntity<>(apiErrorResponse,HttpStatus.BAD_REQUEST);
        }
    }


    

    
}
