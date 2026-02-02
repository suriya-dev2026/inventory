package com.inventory.inventory.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.Dto.ExpiryProductsDto;
import com.inventory.inventory.messages.ProductMessage;
import com.inventory.inventory.model.Product;
import com.inventory.inventory.request.AddProductRequest;
import com.inventory.inventory.request.ProductRequest;
import com.inventory.inventory.request.UpdateProductRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(value = "product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllActiveProducts(){
        try{
            List<Product> product = productService.getAllProducts();
            if(product == null || product.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.LOAD_PRODUCTS, 400);
            response.setData(product);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Integer id){
        try{
            Product product = productService.getProductById(id);
            if(product == null){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.LOAD_PRODUCT, 400);
            response.setRequestInfo(product);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse> saveProduct(@Valid @RequestBody AddProductRequest addProductRequest){
       
        try{
            Product product = new Product();
            product.setCategoryId(addProductRequest.getCategoryId());
            product.setSupplierId(addProductRequest.getSupplierId());
            product.setProductName(addProductRequest.getProductName());
            product.setPrice((addProductRequest.getPrice()));
            product.setReOrderLevel(addProductRequest.getReOrderLevel());
            product.setExpiryDate((addProductRequest.getExpiryDate()));
            Product newProduct = productService.addProduct(product);
            ApiResponse response = new ApiResponse("error",ProductMessage.ADD_PRODUCT, 200);
            response.setRequestInfo(newProduct);
            return new ResponseEntity<>(response,HttpStatus.OK);
            }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateProduct(@Valid @RequestBody UpdateProductRequest updateProductRequest){
        try{
            Product product = productService.updateProduct(updateProductRequest);
            ApiResponse response = new ApiResponse("error",ProductMessage.UPDATE_PRODUCT, 200);
            response.setRequestInfo(product);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping("/update/status")
    public ResponseEntity<ApiResponse> getAllActiveProducts(@Valid @RequestBody ProductRequest productRequest){
        try{
            Product product = productService.updateStatus(productRequest);
            if(product == null){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.UPDATE_STATUS, 400);
            response.setRequestInfo(product);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteProductById(@PathVariable Integer id){
        try{
            Product product = productService.deleteProductById(id);
            if(product == null){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.DELETE_PRODUCT, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/search/{productName}/{sortOrder}")
    public ResponseEntity<ApiResponse> getProductByName(@PathVariable String productName, @PathVariable String sortOrder){
        try{
            List<com.inventory.inventory.Dto.ProductDto> productDto = productService.getProductByName(productName,sortOrder);
            if(productDto == null || productDto.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.LOAD_PRODUCTS, 400);
            response.setData(productDto);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/ascending")
    public ResponseEntity<ApiResponse> getAllProductsByAscending(){
        try{
            List<Product> product = productService.getAllProductsByAsc();
            if(product == null || product.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.LOAD_PRODUCTS, 400);
            response.setData(product);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/expired")
    public ResponseEntity<ApiResponse> getAllExpiredProducts(){
        try{
            List<ExpiryProductsDto> product = productService.findExpiryProducts();
            if(product == null || product.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.EXPIRY_PRODUCTS, 400);
            response.setData(product);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

}
