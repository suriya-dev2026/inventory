package com.inventory.inventory.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.Dto.PendingItemsDto;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Order;
import com.inventory.inventory.model.OrderItemReceived;
import com.inventory.inventory.model.Product;
import com.inventory.inventory.model.Stock;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.OrderItemReceivedRepository;
import com.inventory.inventory.repository.StockRepository;
//import com.inventory.inventory.repository.OrderItemRepository;
//import com.inventory.inventory.repository.OrderRepository;
//import com.inventory.inventory.repository.ProductRepository;
import com.inventory.inventory.request.OrderItemReceivedRequest;
import com.inventory.inventory.request.OrderReceivedRequest;
import com.inventory.inventory.utility.AppUtility;

import jakarta.transaction.Transactional;

@Service
public class OrderItemReceivedService {

    @Autowired
    private OrderItemReceivedRepository orderItemReceivedRepository;

    @Autowired
    private StockService stockService;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ActivityLogService activityLogService;

    @Autowired
    private ProductPriceHistoryService productPriceHistoryService;
   

    public List<OrderItemReceived> getAllOrderItemsReceived(){
        return orderItemReceivedRepository.findAll();
    }

    public OrderItemReceived getOrderItemReceivedById(Integer id){
        return orderItemReceivedRepository.findById(id).orElseThrow(()-> new RecordNotFoundException("order items received " +id+ " is not found"));
    }

    public OrderItemReceived addOrderItemReceived(OrderReceivedRequest orderReceivedRequest) throws Exception{
        OrderItemReceived orderItemReceived = new OrderItemReceived();
        orderItemReceived.setOrderId(orderReceivedRequest.getOrderId());
        orderItemReceived.setProductId(orderReceivedRequest.getProductId());
        orderItemReceived.setOrderedQuantity(orderReceivedRequest.getOrderedQuantity());
        orderItemReceived.setReceivedQuantity(orderReceivedRequest.getReceivedQuantity());
        orderItemReceived.setPrice(orderReceivedRequest.getPrice());
        orderItemReceived.setExpiryDate(orderReceivedRequest.getExpiryDate());
        OrderItemReceived savedOrderItemReceived = orderItemReceivedRepository.save(orderItemReceived);
        User user = AppUtility.getLoggedUser();
        String addJsonOrderItemReceived = addOrderItemReceived(savedOrderItemReceived);
        activityLogService.addActivityLog(user.getId(), "OrderItemReceived", "insert", null, addJsonOrderItemReceived);
        return savedOrderItemReceived;
    }

    // public List<OrderItemReceived> addOrderReceivedItems(List<OrderItemReceivedRequest> orderItemReceivedRequest){
    //     List<OrderItemReceived> items =new ArrayList<>();
    //     OrderItemReceived orderItemReceived = new OrderItemReceived();
    //     for(OrderItemReceivedRequest request : orderItemReceivedRequest){
    //         Order order = orderRepository.findById(request.getOrderId()).orElseThrow(()-> new RecordNotFoundException("order id " +request.getOrderId()+ "is not found"));
    //         orderItemReceived.setOrderId(request.getOrderId());
    //         Product product = productRepository.findById(request.getProductId()).orElseThrow(()-> new RecordNotFoundException("product id "+request.getProductId()+" is not found"));
    //         orderItemReceived.setProductId(request.getProductId());
    //         orderItemReceived.setOrderedQuantity(request.getOrderedQuantity());
    //         orderItemReceived.setReceivedQuantity(request.getReceivedQuantity());
    //         orderItemReceived.setPrice(request.getPrice());
    //         OrderItemReceived newOrderItemReceived = orderItemReceivedRepository.save(orderItemReceived);
    //         items.add(newOrderItemReceived);
    //     }
    //     return items;
    
    // }

    @Transactional
    public Map<String,Object> saveReceivedItems(OrderItemReceivedRequest orderItemReceivedRequest) throws Exception{
        Map<String,Object> response = new HashMap<>();
        List<OrderItemReceived> savedItems = new ArrayList<>();
        
        List<OrderReceivedRequest> request = orderItemReceivedRequest.getReceivedItems();
        
        if(request != null){
            for(OrderReceivedRequest req : request){
                Order order = orderService.getOrderById(req.getOrderId());
                OrderItemReceived newOrderItemReceived = addOrderItemReceived(req);
                String addJsonOrderItemReceived = addOrderItemReceived(newOrderItemReceived);
                savedItems.add(newOrderItemReceived);
                response.put("receivedItems",savedItems);
                Stock stock = stockService.findStockByProductId(newOrderItemReceived.getProductId());
                Integer quantity = stock.getAvailableQuantity() + newOrderItemReceived.getReceivedQuantity();
                stock.setAvailableQuantity(quantity);
                stockRepository.save(stock);
                Product product = productService.productPrice(newOrderItemReceived.getProductId(), newOrderItemReceived.getExpiryDate());
                productPriceHistoryService.addProductPrice(newOrderItemReceived.getProductId(),newOrderItemReceived.getOrderId(),order.getUserId(),product.getPrice(),newOrderItemReceived.getPrice());
            }
        }
        return response;
    }

    // @Transactional
    // public Map<String,Object> addReceivedItems(OrderItemReceivedRequest orderItemReceivedRequest){
    //     Map<String,Object> response = new HashMap<>();
    //     List<OrderItemReceived> savedItems = new ArrayList<>();
        
    //     List<OrderReceivedRequest> request = orderItemReceivedRequest.getReceivedItems();
        
    //     if(request != null){
    //         for(OrderReceivedRequest req : request){
    //             Order order = orderRepository.findById(req.getOrderId()).orElseThrow(()-> new RecordNotFoundException("order is " +req.getOrderId()+" is not found"));
    //             OrderItemReceived orderItemReceived = new OrderItemReceived();
    //             orderItemReceived.setOrderId(req.getOrderId());
    //             orderItemReceived.setProductId(req.getProductId());
    //             orderItemReceived.setOrderedQuantity(req.getOrderedQuantity());
    //             orderItemReceived.setReceivedQuantity(req.getReceivedQuantity());
    //             orderItemReceived.setPrice(req.getPrice());
    //             orderItemReceived.setExpiryDate(req.getExpiryDate());
    //             OrderItemReceived newOrderItemReceived = orderItemReceivedRepository.save(orderItemReceived);
    //             savedItems.add(newOrderItemReceived);
    //             response.put("receivedItems",savedItems);
    //             Stock stock = stockRepository.findByProductId(newOrderItemReceived.getProductId()).orElseThrow(() -> new RecordNotFoundException("product id " +newOrderItemReceived.getProductId()+ " is not found"));
    //             Integer quantity = stock.getAvailableQuantity() + newOrderItemReceived.getReceivedQuantity();
    //             stock.setAvailableQuantity(quantity);
    //             stockRepository.save(stock);
    //             Product product = productRepository.findById(newOrderItemReceived.getProductId()).orElseThrow(() -> new RecordNotFoundException("product id " + newOrderItemReceived.getProductId()+ " is not found"));
    //             ProductPriceHistory productPriceHistory = new ProductPriceHistory();
    //             productPriceHistory.setProductId(newOrderItemReceived.getProductId());
    //             productPriceHistory.setOrderId(newOrderItemReceived.getOrderId());
    //             productPriceHistory.setUserId(order.getUserId());
    //             productPriceHistory.setCurrentPrice(product.getPrice());
    //             productPriceHistory.setRevisedPrice(newOrderItemReceived.getPrice());
    //             productPriceHistoryRepository.save(productPriceHistory);
    //             product.setPrice(newOrderItemReceived.getPrice());
    //             product.setExpiryDate(newOrderItemReceived.getExpiryDate());
    //             productRepository.save(product);
    //         }
    //     }
    //     return response;
    // }

    // @Transactional
    // public Map<String,Object> updateReceivedItems(Integer id ,OrderItemReceivedRequest orderItemReceivedRequest){
    //    OrderItemReceived orderItemReceived = getOrderItemReceivedById(id);
    //    if(orderItemReceived != null){
    //         addReceivedItems(orderItemReceivedRequest);
    //    }
    //    return null;
    // }

    public void deleteOrderItemReceivedById(Integer id) throws Exception{
        OrderItemReceived orderItemReceived = getOrderItemReceivedById(id);
        Stock stock = stockRepository.findByProductId(orderItemReceived.getProductId()).orElseThrow(() -> new RecordNotFoundException("product id " + orderItemReceived.getProductId() + " is not found"));
        if(stock.getAvailableQuantity() >0){
            throw new Exception("Delete not allowed! Stock is still available for this product id  " +orderItemReceived.getProductId());
        }
        orderItemReceived.setStatus(AppConstants.INACTIVE);
        orderItemReceivedRepository.save(orderItemReceived);
    }

    public List<PendingItemsDto> pendingQuantity(){
        return orderItemReceivedRepository.pendingItemsQuantity();
    }

    private String addOrderItemReceived(OrderItemReceived savedOrderItemReceived){
        return "{"
            + "\"Id\":\"" + savedOrderItemReceived.getId()+ "\","
            + "\"orderId\":\"" + savedOrderItemReceived.getOrderId() + "\","
            + "\"productId\":\"" + savedOrderItemReceived.getProductId() + "\","
            + "\"orderedQuantity\":\"" + savedOrderItemReceived.getOrderedQuantity() + "\","
            + "\"receivedQuantity\":\"" + savedOrderItemReceived.getReceivedQuantity() + "\","
            + "\"price\":\"" + savedOrderItemReceived.getPrice() + "\","
            + "\"expiryDate\":\"" + savedOrderItemReceived.getExpiryDate() + "\" "
            + "}";
        
    }

}
