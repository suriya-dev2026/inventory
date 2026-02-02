package com.inventory.inventory.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.messages.SupplierMessage;
import com.inventory.inventory.model.Supplier;
import com.inventory.inventory.request.SupplierRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.SupplierService;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value ="supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllSuppliers(){
        try{
            List<Supplier> supplier = supplierService.getAllSuppliers();
            if(supplier == null || supplier.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",SupplierMessage.SUPPLIER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SupplierMessage.LOAD_SUPPLIERS, 400);
            response.setData(supplier);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getSupplierById(@PathVariable Integer id){
        try{
            Supplier supplier = supplierService.getSupplierById(id);
            if(supplier == null){
                ApiResponse errorResponse = new ApiResponse("error",SupplierMessage.SUPPLIER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SupplierMessage.LOAD_SUPPLIER, 400);
            response.setRequestInfo(supplier);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addSupplier(@Valid @RequestBody SupplierRequest supplierRequest){
        try{
            Supplier supplier = supplierService.addSupplier(supplierRequest);
            ApiResponse response = new ApiResponse("error",SupplierMessage.ADD_SUPPLIER, 200);
            response.setRequestInfo(supplier);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateSupplier(@Valid @RequestBody SupplierRequest supplierRequest){
        try{
            Supplier supplier = supplierService.updateSupplier(supplierRequest);
            if(supplier == null){
                ApiResponse errorResponse = new ApiResponse("error",SupplierMessage.SUPPLIER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",SupplierMessage.UPDATE_SUPPLIER, 200);
            response.setRequestInfo(supplier);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteSupplierById(@PathVariable Integer id){
        try{
            supplierService.deleteSupplierById(id);
            // if(supplier == null){
            //     ApiResponse errorResponse = new ApiResponse("error",SupplierMessage.SUPPLIER, 400);
            //     return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            // }
            ApiResponse response = new ApiResponse("success",SupplierMessage.DELETE_SUPPLIER, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
