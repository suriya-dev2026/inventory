package com.inventory.inventory.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.Dto.PendingItemsDto;
import com.inventory.inventory.messages.OrderItemReceivedMessage;
import com.inventory.inventory.model.OrderItemReceived;
import com.inventory.inventory.request.OrderItemReceivedRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.OrderItemReceivedService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(value = "order/received")
@Validated
public class OrderItemReceivedController {

    @Autowired
    private OrderItemReceivedService orderItemReceivedService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllOrderItemsReceived(){
        try{
            List<OrderItemReceived> orderItemReceived = orderItemReceivedService.getAllOrderItemsReceived();
            if(orderItemReceived == null || orderItemReceived.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error", OrderItemReceivedMessage.ORDER_ITEM_RECEIVED, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", OrderItemReceivedMessage.LOAD_ORDER_ITEMS_RECEIVED, 400);
            apiResponse.setData(orderItemReceived);
            return new ResponseEntity<>(apiResponse,HttpStatus.OK);
        }catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error", e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getOrderItemsReceivedById(@PathVariable Integer id){
        try{
            OrderItemReceived orderItemReceived = orderItemReceivedService.getOrderItemReceivedById(id);
            if(orderItemReceived == null){
                ApiResponse errorResponse = new ApiResponse("error", OrderItemReceivedMessage.ORDER_ITEM_RECEIVED, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", OrderItemReceivedMessage.LOAD_ORDER_ITEM_RECEIVED, 400);
            apiResponse.setRequestInfo(orderItemReceived);
            return new ResponseEntity<>(apiResponse,HttpStatus.OK);
        }catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error", e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    // @PostMapping("/add")
    // public ResponseEntity<ApiResponse> addOrderItems(@Valid @RequestBody List<@Valid OrderItemReceivedRequest> orderItemReceivedRequest){
    //     try{
    //         List<OrderItemReceived> orderItemReceiveds = orderItemReceivedService.addOrderReceivedItems(orderItemReceivedRequest);
    //         ApiResponse response = new ApiResponse("success",OrderItemReceivedMessage.ADD_ORDER_ITEM_RECEIVED, 200);
    //         response.setRequestInfo(orderItemReceiveds);
    //         return new ResponseEntity<>(response,HttpStatus.OK);
    //     }
    //     catch(Exception e){
    //         ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 500);
    //         return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addOrderItemReceived(@Valid @RequestBody OrderItemReceivedRequest orderItemReceivedRequest){
        try{
            Map<String,Object> orderItemReceived = orderItemReceivedService.saveReceivedItems(orderItemReceivedRequest);
            ApiResponse apiResponse = new ApiResponse("success", OrderItemReceivedMessage.ADD_ORDER_ITEM_RECEIVED, 400);
            apiResponse.setRequestInfo(orderItemReceived);
            return new ResponseEntity<>(apiResponse,HttpStatus.OK);
        }catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error", e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    
    // @PutMapping("/update/id/{id}")
    // public ResponseEntity<ApiResponse> updateOrderItemReceived(@Valid @PathVariable Integer id,@RequestBody OrderItemReceivedRequest orderItemReceivedRequest){
    //     try{
    //         Map<String,Object> orderItemReceived = orderItemReceivedService.updateReceivedItems(id,orderItemReceivedRequest);
    //         ApiResponse apiResponse = new ApiResponse("success", OrderItemReceivedMessage.UPDATE_ORDER_ITEM_RECEIVED, 200);
    //         apiResponse.setRequestInfo(orderItemReceived);
    //         return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    //     }catch(Exception e){
    //         ApiResponse errorResponse = new ApiResponse("error", e.getMessage(), 500);
    //         return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    //     }
    // }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteOrderItemsReceivedById(@PathVariable Integer id){
        try{
            orderItemReceivedService.deleteOrderItemReceivedById(id);
            ApiResponse apiResponse = new ApiResponse("success", OrderItemReceivedMessage.DELETE_ORDER_ITEM_RECEIVED, 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.OK);
        }catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error", e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/pending")
    public ResponseEntity<ApiResponse> pendingQuantity(){
        try{
            List<PendingItemsDto> orderItemReceived = orderItemReceivedService.pendingQuantity();
            if(orderItemReceived == null || orderItemReceived.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error", OrderItemReceivedMessage.ORDER_ITEM_RECEIVED, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse apiResponse = new ApiResponse("success", OrderItemReceivedMessage.LOAD_ORDER_ITEMS_RECEIVED, 400);
            apiResponse.setData(orderItemReceived);
            return new ResponseEntity<>(apiResponse,HttpStatus.OK);
        }catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error", e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }
}
