package com.inventory.inventory.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.model.SalesItem;
import com.inventory.inventory.pojo.SalesItemPojo;

@Repository
public interface SalesItemRepository extends JpaRepository<SalesItem,Integer>{

    @Query(value = "select s.id,products.product_name,s.quantity from sales_items as s join products on s.product_id = products.id"
            + " where s.quantity =(select max(s2.quantity) from sales_items s2  where s2.product_id = products.id)", nativeQuery = true)
    List<SalesItemPojo>  getMaximumSalesItem();   

    void deleteBySalesId(Integer salesId);
}

