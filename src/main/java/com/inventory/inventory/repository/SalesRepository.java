package com.inventory.inventory.repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.Dto.DailySalesDto;
import com.inventory.inventory.model.Sales;

@Repository
public interface SalesRepository extends JpaRepository<Sales,Integer>{


@Query(value = "select *from sales where created_at >= current_date() -7", nativeQuery = true)
List<Sales> findLastWeekSales();

@Query(value = "select * from sales where created_at between :fromDate and :toDate", nativeQuery=true)
List<Sales> getWeeklySalesList(Date fromDate, Date toDate);

@Query(value = "select bill_no from sales where sales_type = :sales_type order by id desc",nativeQuery = true)
List<String> findLastBillNo(@Param("sales_type") String sales_type);

@Query(value = "select date(created_at) as salesDate, count(id) as totalBills,sum(net_amount)as totalSales"
             +" from sales where date(created_at) = :date group by date(created_at)",nativeQuery = true)
List<DailySalesDto> getDailySalesReport(@Param("date") LocalDate date);

}
