package com.inventory.inventory.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.messages.StockMessage;
import com.inventory.inventory.model.Stock;
import com.inventory.inventory.pojo.LowStockDto;
import com.inventory.inventory.pojo.StockDto;
import com.inventory.inventory.request.StockRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.StockService;

import jakarta.validation.Valid;


@RestController
@RequestMapping(value ="stock")
public class StockController {

    @Autowired
    private StockService stockService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllStocks(){
        try{
            List<Stock> stock = stockService.getAllStocks();
            if(stock == null || stock.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",StockMessage.STOCK, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",StockMessage.LOAD_STOCKS, 400);
            response.setData(stock);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getStockById(@PathVariable Integer id){
        try{
            Stock stock = stockService.getStockById(id);
            if(stock == null){
                ApiResponse errorResponse = new ApiResponse("error",StockMessage.STOCK, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",StockMessage.LOAD_STOCK, 400);
            response.setRequestInfo(stock);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    // @PostMapping("/add")
    // public ResponseEntity<ApiResponse> addStock(@Valid @RequestBody StockRequest stockRequest){
    //     try{
    //         Stock stock = stockService.addStock(id, reOrderLevel);
    //         ApiResponse response = new ApiResponse("error",StockMessage.ADD_STOCK, 200);
    //         response.setRequestInfo(stock);
    //         return new ResponseEntity<>(response,HttpStatus.OK);
    //     }
    //     catch(Exception e){
    //         ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
    //         return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateStock(@Valid @RequestBody StockRequest stockRequest){
        try{
            Stock stock = stockService.updateStock(stockRequest);
            if(stock == null){
                ApiResponse errorResponse = new ApiResponse("error",StockMessage.STOCK, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",StockMessage.UPDATE_STOCK, 200);
            response.setRequestInfo(stock);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteStockById(@PathVariable Integer id){
        try{
            Stock stock = stockService.deleteStockById(id);
            if(stock == null){
                ApiResponse errorResponse = new ApiResponse("error",StockMessage.STOCK, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",StockMessage.DELETE_STOCK, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // @GetMapping("/reorder/{productId}")
    // public ResponseEntity<?> checkReorderLevel(@PathVariable Integer productId){
    //     try{
    //         String message = stockService.checkReorderLevel(productId);
    //         ApiResponse response = new ApiResponse("success",message, 200);
    //         return new ResponseEntity<>(response,HttpStatus.OK);  
    //     } 
    //     catch(Exception e){
    //         ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 500);
    //         return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @GetMapping("/lowstocks")
    public ResponseEntity<?> checkStockLevel(){
        try{
            List<LowStockDto> stockDto = stockService.checkLowStocks();
          if(stockDto == null || stockDto.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("success",StockMessage.STOCK_LEVEL, 200);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("success",StockMessage.LOAD_STOCKS, 200);
            response.setData(stockDto);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 500);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }  
    }
    @GetMapping("outofstock")
    public ResponseEntity<ApiResponse> getOutOfStockProducts(){
        try{
            List<StockDto> stock = stockService.getOutOfStockProductList();
            if(stock == null || stock.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",StockMessage.OUT_OF_STOCKS, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",StockMessage.OUT_OF_STOCK, 400);
            response.setData(stock);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }
}
