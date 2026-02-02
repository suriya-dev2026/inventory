package com.inventory.inventory.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.messages.SalesItemMessage;
import com.inventory.inventory.model.SalesItem;
import com.inventory.inventory.pojo.SalesItemPojo;
//import com.inventory.inventory.request.SalesItemRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.SalesItemService;
//import jakarta.validation.Valid;

@RestController
@RequestMapping(value ="salesitem")
public class SalesItemController {

     @Autowired
    private SalesItemService salesItemService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllSalesItems(){
        try{
            List<SalesItem> salesItem = salesItemService.getAllSalesItems();
            if(salesItem == null || salesItem.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",SalesItemMessage.SALES_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesItemMessage.LOAD_SALES_ITEMS, 400);
            response.setData(salesItem);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getSaleItemById(@PathVariable Integer id){
        try{
            SalesItem salesItem = salesItemService.getSalesItemById(id);
            if(salesItem == null){
                ApiResponse errorResponse = new ApiResponse("error",SalesItemMessage.SALES_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesItemMessage.LOAD_SALE_ITEM, 400);
            response.setRequestInfo(salesItem);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    // @PostMapping("/add")
    // public ResponseEntity<ApiResponse> addSalesItem(@Valid @RequestBody SalesItemRequest salesItemRequest){
        // try{
            // SalesItem salesItem = salesItemService.addSalesItem(salesItemRequest);
        //     ApiResponse response = new ApiResponse("error",SalesItemMessage.ADD_SALES_ITEM, 200);
        //     response.setRequestInfo(salesItem);
        //     return new ResponseEntity<>(response,HttpStatus.OK);
        // }
        // catch(Exception e){
        //     ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
        //     return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        // }
    // }

    // @PutMapping("/update")
    // public ResponseEntity<ApiResponse> updateSalesItem(@Valid @RequestBody SalesItemRequest salesItemRequest){
    //     try{
    //         SalesItem salesItem = salesItemService.updateSales(salesItemRequest);
    //         if(salesItem == null){
    //             ApiResponse errorResponse = new ApiResponse("error",SalesItemMessage.SALES_ITEM, 400);
    //             return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //         }
    //         ApiResponse response = new ApiResponse("error",SalesItemMessage.UPDATE_SALES_ITEM, 200);
    //         response.setRequestInfo(salesItem);
    //         return new ResponseEntity<>(response,HttpStatus.OK);
    //     }
    //     catch(Exception e){
    //         ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
    //         return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteSalesItemById(@PathVariable Integer id){
        try{
            SalesItem salesItem = salesItemService.deleteSalesItemById(id);
            if(salesItem == null){
                ApiResponse errorResponse = new ApiResponse("error",SalesItemMessage.SALES_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesItemMessage.DELETE_SALES_ITEM, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/maxsale")
    public ResponseEntity<ApiResponse> getMaxSaleProduct(){
        try{
            List<SalesItemPojo> salesItemPojo = salesItemService.getMaximumSaleItems();
            if(salesItemPojo == null || salesItemPojo.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",SalesItemMessage.SALES_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesItemMessage.LOAD_SALES_ITEMS, 400);
            response.setData(salesItemPojo);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }
}
