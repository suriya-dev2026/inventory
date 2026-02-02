package com.inventory.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.Dto.ExpiryProductsDto;
import com.inventory.inventory.model.Product;
import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{

     boolean existsById(Integer id);

     List<Product> findByStatus(String status);

     Optional<Product> findByIdAndStatus(Integer id ,String status);

     @Query(value = "select * from products where product_name like :productName order by product_name asc", nativeQuery =true)
     List<Product> searchByProductNameAsc(String productName);

     @Query(value = "select * from products where product_name like :productName order by product_name desc", nativeQuery =true)
     List<Product> searchByProductNameDesc(String productName);


     // @Query(value = "select * from products where product_name like :productName order by product_name :sortOrder", nativeQuery =true)
     // List<Product> searchByProductName(String productName, String sortOrder);

     @Query(value = "select products.id,products.product_name,products.expiry_date ,"
                    + " case when expiry_date < curdate() then 'Expired' "
                    + " when expiry_date between curdate() and Date_ADD(curdate(),interval 7 day) then 'Expiry 7 Days' "
                    + " when expiry_date between curdate() and Date_ADD(curdate(),interval 30 day) then 'Expiry 30 Days' "
                    + " End as expiry_status from products where expiry_date<Date_ADD(curdate(),interval 30 day)"
                    + " order by expiry_date asc",nativeQuery=true)
     List<ExpiryProductsDto> findExpiryProducts();
}
