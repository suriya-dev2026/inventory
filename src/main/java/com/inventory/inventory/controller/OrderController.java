package com.inventory.inventory.controller;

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
import com.inventory.inventory.messages.OrderMessage;
import com.inventory.inventory.model.Order;
import com.inventory.inventory.request.OrderDateRangeRequest;
import com.inventory.inventory.request.OrderRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.OrderService;
import jakarta.validation.Valid;


@RestController
@RequestMapping(value ="order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllOrders(){
        try{
            List<Order> order = orderService.getAllOrders();
            if(order == null || order.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.LOAD_ORDERS, 400);
            response.setData(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getOrderById(@PathVariable Integer id){
        try{
            Order order = orderService.getOrderById(id);
            if(order == null){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.LOAD_ORDER, 400);
            response.setRequestInfo(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addOrder(@Valid @RequestBody OrderRequest orderRequest){
        try{
            Map<String,Object> order = orderService.addOrder(orderRequest);
            ApiResponse response = new ApiResponse("success",OrderMessage.ADD_ORDER, 200);
            response.setRequestInfo(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateStock(@Valid @PathVariable Integer id, @RequestBody OrderRequest orderRequest){
        try{
            Map<String,Object> order = orderService.updateOrder(id, orderRequest);
            if(order == null){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.UPDATE_ORDER, 200);
            response.setRequestInfo(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteOrderById(@PathVariable Integer id){
        try{
            Order order = orderService.deleteOrderById(id);
            if(order == null){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.DELETE_ORDER, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/weekly")
    public ResponseEntity<ApiResponse> getWeeklyOrderList(){
        try{
            List<Order> order = orderService.getWeeklyOrderList();
            if(order == null || order.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.LOAD_ORDERS, 400);
            response.setData(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/monthly")
    public ResponseEntity<ApiResponse> getMonthlyOrderList(){
        try{
            List<Order> order = orderService.getMonthlyOrderList();
            if(order == null || order.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.LOAD_ORDERS, 400);
            response.setData(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/date-range")
    public ResponseEntity<ApiResponse> getOrderByDateRange(@Valid @RequestBody OrderDateRangeRequest orderDateRangeRequest){
        try{
            List<Order> order = orderService.getOrderByDateRange(orderDateRangeRequest);
            if(order == null || order.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",OrderMessage.ORDER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderMessage.LOAD_ORDERS, 400);
            response.setData(order);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }
}
