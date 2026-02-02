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
import com.inventory.inventory.messages.CounterMessage;
import com.inventory.inventory.model.Counter;
import com.inventory.inventory.request.CounterRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.CounterService;

import jakarta.validation.Valid;


@RestController
@RequestMapping(value = "counter")
public class CounterController {

    @Autowired
    private CounterService counterService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllCounters(){
        try{
            List<Counter> counter = counterService.getAllCounters();
            if(counter == null || counter.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",CounterMessage.COUNTER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CounterMessage.LOAD_COUNTERS, 400);
            response.setData(counter);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getCounterById(@PathVariable Integer id){
        try{
            Counter counter = counterService.getCounterById(id);
            if(counter == null){
                ApiResponse errorResponse = new ApiResponse("error",CounterMessage.COUNTER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CounterMessage.LOAD_COUNTER, 400);
            response.setRequestInfo(counter);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addCounter(@Valid @RequestBody CounterRequest counterRequest){
        try{
            Counter counter = counterService.addCounter(counterRequest);
            ApiResponse response = new ApiResponse("error",CounterMessage.ADD_COUNTER, 200);
            response.setRequestInfo(counter);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateCounter(@Valid @RequestBody CounterRequest counterRequest){
        try{
            Counter counter = counterService.updateCounter(counterRequest);
            if(counter == null){
                ApiResponse errorResponse = new ApiResponse("error",CounterMessage.COUNTER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CounterMessage.UPDATE_COUNTER, 200);
            response.setRequestInfo(counter);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteCounterById(@PathVariable Integer id){
        try{
            Counter counter = counterService.deleteCounterById(id);
            if(counter == null){
                ApiResponse errorResponse = new ApiResponse("error",CounterMessage.COUNTER, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CounterMessage.DELETE_COUNTER, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
