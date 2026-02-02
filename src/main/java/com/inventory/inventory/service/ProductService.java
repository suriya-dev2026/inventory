package com.inventory.inventory.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.inventory.inventory.Dto.ExpiryProductsDto;
import com.inventory.inventory.Dto.ProductDto;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Product;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.ProductRepository;
import com.inventory.inventory.request.AddProductRequest;
import com.inventory.inventory.request.ProductRequest;
import com.inventory.inventory.request.UpdateProductRequest;
import com.inventory.inventory.utility.AppUtility;

import jakarta.transaction.Transactional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ActivityLogService activityLogService;

    @Autowired
    private StockService stockService;

    public List<Product> getAllProducts() throws NullPointerException, Exception{
        return productRepository.findByStatus("active");
    }

    public Product getProductById(Integer id){
        return productRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("product id " + id + " is not found"));
    }
    
    @Transactional
    public Product addProduct(Product product) throws Exception{
        Product saveProduct = productRepository.save(product);
        stockService.addStock(saveProduct.getId());
        User user = AppUtility.getLoggedUser();
        String productJson = addProductJson(saveProduct);
        activityLogService.addActivityLog(user.getId(), "Product", "insert", null, productJson);
        return saveProduct;
    }

    // @Transactional
    // public Product saveProduct(ProductRequest productRequest){
    //     Product saveProduct = null;
    //     boolean isNew = (productRequest.getId() == null);
    //     if(isNew){
    //         saveProduct = addProduct(null);
    //         stockService.addStock(saveProduct.getId(),saveProduct.getReOrderLevel());
    //     }
    //     else{
    //         updateProduct(null);
            
    //     }
        
    //     // if(isNew){
    //     //     stockService.addStock(saveProduct.getId(),saveProduct.getReOrderLevel());
    //     // }
    //     // else{
    //     //      stockService.getStockById(saveProduct.getId());
    //     //      stockService.addStock(saveProduct.getId(),saveProduct.getReOrderLevel());
    //     // }
    //     return saveProduct;
    // }
        
    public Product updateProduct(UpdateProductRequest updateProductRequest) throws Exception{
        Product product = productRepository.findByIdAndStatus(updateProductRequest.getId(),AppConstants.ACTIVE).orElseThrow(() -> new RecordNotFoundException("product id " + updateProductRequest.getId() + " is not found"));
        String existingProductJson = addProductJson(product);
        product.setCategoryId(updateProductRequest.getCategoryId());
        product.setSupplierId(updateProductRequest.getSupplierId());
        product.setProductName(updateProductRequest.getProductName());
        product.setPrice((updateProductRequest.getPrice()));
        product.setExpiryDate(updateProductRequest.getExpiryDate());
        product.setReOrderLevel(updateProductRequest.getReOrderLevel());
        Product updatedProduct =  productRepository.save(product);
        User user = AppUtility.getLoggedUser();
        String updatedProductJson = addProductJson(updatedProduct);
        activityLogService.addActivityLog(user.getId(), "Product", "update", existingProductJson, updatedProductJson);
        return updatedProduct;
    }

    public Product updateStatus(ProductRequest productRequest){
        Product product = productRepository.findById(productRequest.getId()).orElseThrow(() -> new RecordNotFoundException("product id " + productRequest.getId() + " is not found"));
        product.setStatus(productRequest.getStatus());
        return productRepository.save(product);
    }

    public Product deleteProductById(Integer id) throws Exception{
        Product product =productRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("product id " + id + " is not found"));
        product.setStatus(AppConstants.INACTIVE);
        Product deleteProduct = productRepository.save(product);
        User user = AppUtility.getLoggedUser();
        String deleteJsonProduct = "{"
            + "\"Id\":\" " + product.getId()
            +"}";
        activityLogService.addActivityLog(user.getId(), "Product", "Delete", null, deleteJsonProduct);
        return deleteProduct;
    }

    public List<ProductDto> getProductByName(String productName,String sortOrder){
        List<Product> productList = null;
       
        // String nameLike = "%" + productName + "%";
        if(sortOrder.equalsIgnoreCase("asc")){
            productList = productRepository.searchByProductNameAsc('%' +productName+ '%');
        }
        else
        if(sortOrder.equalsIgnoreCase("desc")){
            productList = productRepository.searchByProductNameDesc('%' +productName+ '%');
        }
        List<ProductDto> productDto = new ArrayList<>();
        if(productList != null){
            for(Product product : productList){
              ProductDto pr = new ProductDto();
              pr.setProductName(product.getProductName());
              pr.setPrice((product.getPrice()));
              productDto.add(pr);
        }
    }
        return productDto;
    }

    public List<Product> getAllProductsByAsc(){
        return productRepository.findAll(Sort.by("productName").ascending());
    }

    
    // public List<Product> getExpiredProduct(){
    //     List<Product> allProducts = productRepository.findAll();
    //     List<Product> expiredProduct = new ArrayList<>();
    //     LocalDate today = LocalDate.now();
    //     for(Product products : allProducts){
    //         if(products.getExpiryDate() != null && products.getExpiryDate().isBefore(today) ){
    //             expiredProduct.add(products);
    //         }
    //     }
    //     return expiredProduct;
    // }

    public Product productPrice(Integer id,LocalDate expiryDate){
        Product product = getProductById(id);
        product.setExpiryDate(expiryDate);
        return productRepository.save(product);
    }

    public List<ExpiryProductsDto> findExpiryProducts(){
        return productRepository.findExpiryProducts();
    }

    private String addProductJson(Product savedProduct){
            return "{"
            + "\"Id\":\"" + savedProduct.getId()+ "\","
            + "\"categoryId\":\"" + savedProduct.getCategoryId() + "\","
            + "\"supplierId\":\"" + savedProduct.getSupplierId() + "\","
            + "\"productName\":\"" + savedProduct.getProductName() + "\","
            + "\"price\":\"" + savedProduct.getPrice() + "\","
            + "\"reOrderLevel\":\"" + savedProduct.getReOrderLevel() + "\","
            + "\"expiryDate\":\"" + savedProduct.getExpiryDate() + "\""
            + "}";
    }
}
