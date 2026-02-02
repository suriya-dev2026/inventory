package com.inventory.inventory.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Order;
import com.inventory.inventory.model.OrderItem;
import com.inventory.inventory.repository.OrderItemRepository;
import com.inventory.inventory.repository.OrderRepository;
import com.inventory.inventory.request.OrderDateRangeRequest;
import com.inventory.inventory.request.OrderItemRequest;
import com.inventory.inventory.request.OrderRequest;
import com.inventory.inventory.utility.AppUtility;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemService orderItemService;

    @Autowired
    private OrderItemRepository orderItemRepository;

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Order getOrderById(Integer id){
        return orderRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("order id " + id + " is not found"));
    }
    
    @Transactional
    public Map<String,Object> addOrder(OrderRequest orderRequest){
        Order order  = new Order();
        Map<String,Object> counterOrder = new HashMap<>();
        List<OrderItem> counterOrderItem = new ArrayList<>();
        order.setUserId(orderRequest.getUserId());
        order.setSupplierId(orderRequest.getSupplierId());
        order.setOrderDate((orderRequest.getOrderDate()));
        Order newOrder = orderRepository.save(order);
        counterOrder.put("order", newOrder);
        List<OrderItemRequest> orderItems = orderRequest.getOrderItems();
        if(orderItems != null){
            for(OrderItemRequest orderItem: orderItems){
                OrderItem newOrderItem = orderItemService.addOrderItem(orderItem,newOrder.getId());
                counterOrderItem.add(newOrderItem);
            }
        }
        counterOrder.put("orderItems", counterOrderItem);
        return counterOrder;
    }

    public Map<String,Object> updateOrder(Integer id,OrderRequest orderRequest){
        OrderItem orderItem =  orderItemRepository.findById(id).orElseThrow(()-> new RecordNotFoundException("order id " + id + " is not found"));
        if(orderItem != null)
        {
            orderItemRepository.deleteByOrderId(id);
        }
        orderRepository.deleteById(id);
        return addOrder(orderRequest);
    }

    public Order deleteOrderById(Integer id){
        Order order = orderRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("order id " + id + " is not found"));
        order.setStatus(AppConstants.INACTIVE);
        return orderRepository.save(order);
    }

    public List<Order> getWeeklyOrderList(){
        Date firstDayOfWeek = AppUtility.firstDayOfWeek(0);
        Date lastDayOfWeek  = AppUtility.firstDayOfWeek(6);
        return orderRepository.getWeeklyOrderList(firstDayOfWeek, lastDayOfWeek);
    }

    public List<Order> getMonthlyOrderList(){
        int daysInMonth = LocalDate.now().lengthOfMonth();
		//System.out.println(daysInMonth);
		LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
		Date firstDateOfMonth = Date.from(firstDay.atStartOfDay(ZoneId.systemDefault()).toInstant());
		Date lastDateOfMonth = AppUtility.lastDayOfMonth(daysInMonth-1);
		//System.out.println("First date of month" +firstDateOfMonth);
		//System.out.println("Last date of month" +lastDateOfMonth);
		return orderRepository.getMonthlyOrderList(firstDateOfMonth, lastDateOfMonth);
    }

    public List<Order> getOrderByDateRange(OrderDateRangeRequest orderDateRangeRequest){
        return orderRepository.getOrderByDateRange(orderDateRangeRequest.getFromDate(),orderDateRangeRequest.getToDate());
    }
}
