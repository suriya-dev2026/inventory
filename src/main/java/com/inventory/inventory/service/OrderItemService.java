package com.inventory.inventory.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.OrderItem;
import com.inventory.inventory.repository.OrderItemRepository;
import com.inventory.inventory.request.OrderItemRequest;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    public List<OrderItem> getAllOrderItems(){
        return orderItemRepository.findAll();
    }

    public OrderItem getOrderItemById(Integer id){
        return orderItemRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("order item id " + id + " is not found"));
    }
    
    public OrderItem addOrderItem(OrderItemRequest orderItemRequest,Integer orderId){
        OrderItem orderItem = new OrderItem();
        orderItem.setOrderId(orderId);
        orderItem.setProductId(orderItemRequest.getProductId());
        orderItem.setQuantity(orderItemRequest.getQuantity());
        return orderItemRepository.save(orderItem);
    }

    public OrderItem updateOrderItem(OrderItemRequest orderItemRequest){
        OrderItem orderItem = orderItemRepository.findById(orderItemRequest.getId()).orElseThrow(() -> new RecordNotFoundException("order item id " + orderItemRequest.getId() + " is not found"));
        // orderItem.setOrderId(orderItemRequest.getOrderId());
        orderItem.setProductId(orderItemRequest.getProductId());
        orderItem.setQuantity(orderItemRequest.getQuantity());
        return orderItemRepository.save(orderItem);
    }

    public OrderItem deleteOrderItemById(Integer id){
        OrderItem orderItem = orderItemRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("order item id " + id + " is not found"));
        orderItem.setStatus(AppConstants.INACTIVE);
        return orderItemRepository.save(orderItem);
    }
    
}
