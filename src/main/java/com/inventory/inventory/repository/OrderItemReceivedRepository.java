package com.inventory.inventory.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.inventory.inventory.Dto.PendingItemsDto;
import com.inventory.inventory.model.OrderItemReceived;


@Repository
public interface OrderItemReceivedRepository extends JpaRepository<OrderItemReceived,Integer>{

    void deleteByOrderId(Integer orderId);
    
    @Query(value = "select oir.order_id,products.id as product_id,products.product_name,"
            + " oir.ordered_quantity,oir.received_quantity,(oir.ordered_quantity - coalesce(oir.received_quantity,0))"
            + " as pending_quantity from order_items_received oir left join products on oir.product_id =products.id",nativeQuery = true)
    List<PendingItemsDto> pendingItemsQuantity();

}
