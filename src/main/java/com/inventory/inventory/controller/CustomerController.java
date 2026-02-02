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
import com.inventory.inventory.messages.CustomerMessage;
import com.inventory.inventory.model.Customer;
import com.inventory.inventory.request.CustomerRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.CustomerService;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllCustomers(){
        try{
            List<Customer> customer = customerService.getAllCustomer();
            if(customer == null || customer.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",CustomerMessage.CUSTOMER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CustomerMessage.LOAD_CUSTOMERS, 400);
            response.setData(customer);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getCustomerById(@PathVariable Integer id){
        try{
            Customer customer = customerService.getCustomerById(id);
            if(customer == null){
                ApiResponse errorResponse = new ApiResponse("error",CustomerMessage.CUSTOMER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CustomerMessage.LOAD_CUSTOMER, 400);
            response.setRequestInfo(customer);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addCustomer(@Valid @RequestBody CustomerRequest customerRequest){
        try{
            Customer customer = customerService.addCustomer(customerRequest);
            ApiResponse response = new ApiResponse("error",CustomerMessage.ADD_CUSTOMER, 200);
            response.setRequestInfo(customer);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateCustomer(@Valid @RequestBody CustomerRequest customerRequest){
        try{
            Customer customer = customerService.updateCustomer(customerRequest);
            if(customer == null){
                ApiResponse errorResponse = new ApiResponse("error",CustomerMessage.CUSTOMER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CustomerMessage.UPDATE_CUSTOMER, 200);
            response.setRequestInfo(customer);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteCustomerById(@PathVariable Integer id){
        try{
            Customer customer = customerService.deleteCustomerById(id);
            if(customer == null){
                ApiResponse errorResponse = new ApiResponse("error",CustomerMessage.CUSTOMER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CustomerMessage.DELETE_CUSTOMER, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }
}
