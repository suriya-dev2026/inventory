package com.inventory.inventory.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.inventory.Dto.DailySalesDto;
import com.inventory.inventory.messages.SalesMessage;
import com.inventory.inventory.model.Sales;
import com.inventory.inventory.request.SalesRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.SalesService;
import jakarta.validation.Valid;


@RestController
@RequestMapping(value ="sales")
public class SalesController {

    @Autowired
    private SalesService salesService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllSales(){
        try{
            List<Sales> sales = salesService.getAllSales();
            if(sales == null || sales.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.LOAD_SALES, 400);
            response.setData(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getSaleById(@PathVariable Integer id){
        try{
            Sales sales = salesService.getSalesById(id);
            if(sales == null){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.LOAD_SALE, 400);
            response.setRequestInfo(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addSales(@Valid @RequestBody SalesRequest salesRequest){
        try{
            Map<String,Object> sales = salesService.addSales(salesRequest);
            ApiResponse response = new ApiResponse("error",SalesMessage.ADD_SALES, 200);
            response.setRequestInfo(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateSales(@Valid @RequestBody SalesRequest salesRequest){
        try{
            Map<String,Object> sales = salesService.updateSales(salesRequest);
            if(sales == null){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.UPDATE_SALES, 200);
            response.setRequestInfo(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<ApiResponse> editSales(@Valid @PathVariable Integer id ,@RequestBody SalesRequest salesRequest){
        try{
            Map<String,Object> sales = salesService.editSales(id, salesRequest);
            if(sales == null){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.UPDATE_SALES, 200);
            response.setRequestInfo(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteSalesById(@PathVariable Integer id){
        try{
            Sales sales = salesService.deleteSalesById(id);
            if(sales == null){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.DELETE_SALES, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

     @GetMapping("/lastweek")
    public ResponseEntity<ApiResponse> getLastWeekSales(){
        try{
            List<Sales> sales = salesService.getLastWeekSales();
            if(sales == null || sales.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.LOAD_SALES, 400);
            response.setData(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("weekly/sales")
    public ResponseEntity<ApiResponse> getSalesByWeek(){
        try{
            List<Sales> sales = salesService.getWeeklySalesList();
            if(sales == null || sales.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.LOAD_SALES, 400);
            response.setData(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("daily/{date}")
    public ResponseEntity<ApiResponse> getDailySales(@PathVariable LocalDate date){
        try{
            List<DailySalesDto> sales = salesService.dailySalesReport(date);
            if(sales == null ){
                ApiResponse errorResponse = new ApiResponse("error",SalesMessage.SALES, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SalesMessage.LOAD_SALES, 200);
            response.setData(sales);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 500);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

}
