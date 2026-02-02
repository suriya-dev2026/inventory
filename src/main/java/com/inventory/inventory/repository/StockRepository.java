package com.inventory.inventory.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.model.Stock;
import com.inventory.inventory.pojo.LowStockDto;
import com.inventory.inventory.pojo.StockDto;


@Repository
public interface StockRepository extends JpaRepository<Stock,Integer>{

    boolean existsByProductId = false;

    @Query(value = "select stocks.product_id,products.product_name,stocks.available_quantity,products.re_order_level from stocks "
           + " left join products on stocks.product_id = products.id where available_quantity < re_order_level ", nativeQuery = true)
    List<LowStockDto> checkLowStocks();

    @Query(value = "select stocks.product_id, products.product_name,stocks.available_quantity from stocks "+ 
          " left join products on stocks.product_id = products.id where available_quantity = 0 ",nativeQuery = true)
    List<StockDto> outOfStocksList();

    Optional<Stock> findByProductId(Integer productId);

}
