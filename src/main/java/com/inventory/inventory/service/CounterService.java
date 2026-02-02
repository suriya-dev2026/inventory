package com.inventory.inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Counter;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.CounterRepository;
import com.inventory.inventory.request.CounterRequest;
import com.inventory.inventory.utility.AppUtility;

@Service
public class CounterService {

    @Autowired
    private CounterRepository counterRepository;

    @Autowired
    private ActivityLogService activityLogService;

    public List<Counter> getAllCounters(){
        return counterRepository.findAll();
    }

    public Counter getCounterById(Integer id){
        return counterRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("counter id " + id + " is not found"));
    }
    
    public Counter addCounter(CounterRequest counterRequest) throws  Exception{
        Counter counter = new Counter();
        counter.setCounterName(counterRequest.getCounterName());
        Counter addCounter = counterRepository.save(counter);
        User user = AppUtility.getLoggedUser();
        String addJsonCounter = addCounter(addCounter);
        activityLogService.addActivityLog(user.getId(), "Counter", "insert", null, addJsonCounter);
        return addCounter;
    }

    public Counter updateCounter(CounterRequest counterRequest) throws  Exception{
        Counter counter = counterRepository.findById(counterRequest.getId()).orElseThrow(() -> new RecordNotFoundException("counter id " + counterRequest.getId() + " is not found"));
        String existingJsonCounter = addCounter(counter);
        counter.setCounterName(counterRequest.getCounterName());
        Counter updatedCounter = counterRepository.save(counter);
        User user = AppUtility.getLoggedUser();
        String updatedJsonCounter = addCounter(updatedCounter);
        activityLogService.addActivityLog(user.getId(), "Counter", "update", existingJsonCounter, updatedJsonCounter);
        return updatedCounter;
    }

    public Counter deleteCounterById(Integer id) throws  Exception{
        Counter counter =counterRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("counter id " + id + " is not found"));
        counter.setStatus(AppConstants.INACTIVE);
        Counter deletecounter = counterRepository.save(counter);
        User user = AppUtility.getLoggedUser();
        String deleteJsonCounter = addCounter(deletecounter);
        activityLogService.addActivityLog(user.getId(), "Counter", "delete", null, deleteJsonCounter);
        return deletecounter;
    }

    private String addCounter(Counter savedCounter){
         return "{"
            + "\"Id\":\"" + savedCounter.getId()+ "\","
            + "\"categoryName\":\"" + savedCounter.getCounterName() + "\" "
            + "}";
        
    }
}
