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
import com.inventory.inventory.messages.OrderItemMessage;
import com.inventory.inventory.model.OrderItem;
import com.inventory.inventory.request.OrderItemRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.OrderItemService;

import jakarta.validation.Valid;


@RestController
@RequestMapping(value ="orderitem")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllOrderItems(){
        try{
            List<OrderItem> orderItem = orderItemService.getAllOrderItems();
            if(orderItem == null || orderItem.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",OrderItemMessage.ORDER_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderItemMessage.LOAD_ORDER_ITEMS, 400);
            response.setData(orderItem);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getOrderItemById(@PathVariable Integer id){
        try{
            OrderItem orderItem = orderItemService.getOrderItemById(id);
            if(orderItem == null){
                ApiResponse errorResponse = new ApiResponse("error",OrderItemMessage.ORDER_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderItemMessage.LOAD_ORDER_ITEM, 400);
            response.setRequestInfo(orderItem);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    // @PostMapping("/add")
    // public ResponseEntity<ApiResponse> addOrderItem(@Valid @RequestBody OrderItemRequest orderItemRequest){
    //     try{
    //         OrderItem orderItem = orderItemService.addOrderItem(orderItemRequest);
    //         ApiResponse response = new ApiResponse("error",OrderItemMessage.ADD_ORDER_ITEM, 200);
    //         response.setRequestInfo(orderItem);
    //         return new ResponseEntity<>(response,HttpStatus.OK);
    //     }
    //     catch(Exception e){
    //         ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
    //         return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateOrderItem(@Valid @RequestBody OrderItemRequest orderItemRequest){
        try{
            OrderItem orderItem = orderItemService.updateOrderItem(orderItemRequest);
            if(orderItem == null){
                ApiResponse errorResponse = new ApiResponse("error",OrderItemMessage.ORDER_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderItemMessage.UPDATE_ORDER_ITEM, 200);
            response.setRequestInfo(orderItem);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteOrderItemById(@PathVariable Integer id){
        try{
            OrderItem orderItem = orderItemService.deleteOrderItemById(id);
            if(orderItem == null){
                ApiResponse errorResponse = new ApiResponse("error",OrderItemMessage.ORDER_ITEM, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",OrderItemMessage.DELETE_ORDER_ITEM, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
