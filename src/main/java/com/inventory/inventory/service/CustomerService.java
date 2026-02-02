package com.inventory.inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Customer;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.CustomerRepository;
import com.inventory.inventory.request.CustomerRequest;
import com.inventory.inventory.utility.AppUtility;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ActivityLogService activityLogService;

    public List<Customer> getAllCustomer(){
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Integer id){
        return customerRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("customer id " + id + " is not found"));
    }
    
    public Customer addCustomer(CustomerRequest customerRequest) throws  Exception{
        Customer customer = new Customer();
        customer.setCustomerName(customerRequest.getCustomerName());
        customer.setContactNumber(customerRequest.getContactNumber());
        customer.setAddress((customerRequest.getAddress()));
        Customer savedCustomer = customerRepository.save(customer);
        User user = AppUtility.getLoggedUser();
        String addJsonCustomer = addCustomer(savedCustomer);
        activityLogService.addActivityLog(user.getId(), "Customer", "insert", null, addJsonCustomer);
        return savedCustomer;
    }

    public Customer updateCustomer(CustomerRequest customerRequest) throws  Exception{
        Customer customer = customerRepository.findById(customerRequest.getId()).orElseThrow(() -> new RecordNotFoundException("customer id " + customerRequest.getId() + " is not found"));
        String existingJsonCustomer = addCustomer(customer);
        customer.setCustomerName(customerRequest.getCustomerName());
        customer.setContactNumber(customerRequest.getContactNumber());
        customer.setAddress((customerRequest.getAddress()));
        Customer updatedCustomer = customerRepository.save(customer);
        User user = AppUtility.getLoggedUser();
        String updatedJsonCustomer = addCustomer(updatedCustomer);
        activityLogService.addActivityLog(user.getId(), "Customer", "update", existingJsonCustomer, updatedJsonCustomer);
        return updatedCustomer;
    }

    public Customer deleteCustomerById(Integer id){
        Customer customer =customerRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("customer id " + id + " is not found"));
        customer.setStatus(AppConstants.INACTIVE);
        return customerRepository.save(customer);
    }

    private String addCustomer(Customer savedCustomer){
        return "{"
            + "\"Id\":\"" + savedCustomer.getId()+ "\","
            + "\"customerName\":\"" + savedCustomer.getCustomerName() + "\","
            + "\"contactNumber\":\"" + savedCustomer.getContactNumber() + "\","
            + "\"address\":\"" + savedCustomer.getAddress() + "\" "
            + "}";
    }
}
