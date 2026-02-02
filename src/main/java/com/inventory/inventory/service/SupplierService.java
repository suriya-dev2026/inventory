package com.inventory.inventory.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.exceptions.ValidationException;
import com.inventory.inventory.model.Supplier;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.SupplierRepository;
import com.inventory.inventory.request.SupplierRequest;
import com.inventory.inventory.utility.AppUtility;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private ActivityLogService activityLogService;

    public List<Supplier> getAllSuppliers(){
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(Integer id){
        return supplierRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("supplier id " + id + " is not found"));
    }
    
    public Supplier addSupplier(SupplierRequest supplierRequest) throws Exception{
        if(!AppUtility.isValidContactNumber(supplierRequest.getContactNumber())){
            throw new ValidationException("invalid contact number contact number must be 10 digits and start with 6-9");
        }
        Supplier supplier = new Supplier();
        supplier.setSupplierName(supplierRequest.getSupplierName());
        supplier.setContactNumber(supplierRequest.getContactNumber());
        Supplier savedSupplier = supplierRepository.save(supplier);
        User user = AppUtility.getLoggedUser();
        String addJsonSupplier = addJsonSupplier(savedSupplier);
        activityLogService.addActivityLog(user.getId(), "Supplier", "insert", null, addJsonSupplier);;
        return savedSupplier;
    }

    public Supplier updateSupplier(SupplierRequest supplierRequest) throws Exception{
        Supplier supplier = supplierRepository.findById(supplierRequest.getId()).orElseThrow(() -> new RecordNotFoundException("supplier id " + supplierRequest.getId() + " is not found"));
        String existingSupplier = addJsonSupplier(supplier);
        if(!AppUtility.isValidContactNumber(supplierRequest.getContactNumber())){
            throw new ValidationException("invalid contact number contact number must be 10 digits and start with 6-9");
        }
        supplier.setSupplierName(supplierRequest.getSupplierName());
        supplier.setContactNumber(supplierRequest.getContactNumber());
        Supplier updatedSupplier =  supplierRepository.save(supplier);
        User user = AppUtility.getLoggedUser();
        String updateJsonSupplier = addJsonSupplier(updatedSupplier);
        activityLogService.addActivityLog(user.getId(), "Supplier", "update", existingSupplier, updateJsonSupplier);
        return updatedSupplier;
    }

    public void deleteSupplierById(Integer id)throws Exception{
        Supplier supplier = supplierRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("supplier id " + id + " is not found"));
        User user = AppUtility.getLoggedUser();
        String deleteJsonSupplier = "{"
            + "\"Id\":\"" + supplier.getId()
            +"}";
        activityLogService.addActivityLog(user.getId(), "Supplier","delete", null,deleteJsonSupplier);
        supplier.setStatus(AppConstants.INACTIVE);
        supplierRepository.save(supplier);
    }

    private String addJsonSupplier(Supplier savedSupplier){
         return "{"
            + "\"Id\":\"" + savedSupplier.getId()+ "\","
            + "\"supplierName\":\"" + savedSupplier.getSupplierName() + "\","
            + "\"contactNumber\":\"" + savedSupplier.getContactNumber() + "\" "
            + "}";
    }
}

