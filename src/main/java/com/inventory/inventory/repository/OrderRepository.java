package com.inventory.inventory.repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Integer>{

    @Query(value = "select * from orders where order_date between :fromDate and :toDate", nativeQuery=true)
    List<Order> getWeeklyOrderList(Date fromDate, Date toDate);

    @Query(value = "select * from orders where order_date between :fromDate and :toDate", nativeQuery=true)
    List<Order> getMonthlyOrderList(Date fromDate, Date toDate);

    @Query(value = "select * from orders where order_date between :fromDate and :toDate", nativeQuery=true)
    List<Order> getOrderByDateRange(LocalDate fromDate, LocalDate toDate);

}
