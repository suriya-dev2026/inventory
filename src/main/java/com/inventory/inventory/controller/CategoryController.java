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
import com.inventory.inventory.messages.CategoryMessage;
import com.inventory.inventory.model.Category;
import com.inventory.inventory.request.CategoryRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.CategoryService;

import jakarta.validation.Valid;


@RestController
@RequestMapping(value = "category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllCategories(){
        try{
            List<Category> category = categoryService.getAllCategories();
            if(category == null || category.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",CategoryMessage.CATEGORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CategoryMessage.LOAD_CATEGORIES, 400);
            response.setData(category);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse> getCategoryById(@PathVariable Integer id){
        try{
            Category category = categoryService.getCategoryById(id);
            if(category == null){
                ApiResponse errorResponse = new ApiResponse("error",CategoryMessage.CATEGORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CategoryMessage.LOAD_CATEGORY, 400);
            response.setRequestInfo(category);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addCategory(@Valid @RequestBody CategoryRequest categoryRequest){
        try{
            Category category = categoryService.addCategory(categoryRequest);
            ApiResponse response = new ApiResponse("error",CategoryMessage.ADD_CATEGORY, 200);
            response.setRequestInfo(category);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse errorResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateCategory(@Valid @RequestBody CategoryRequest categoryRequest){
        try{
            Category category = categoryService.updateCategory(categoryRequest);
            if(category == null){
                ApiResponse errorResponse = new ApiResponse("error",CategoryMessage.CATEGORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CategoryMessage.UPDATE_CATEGORY, 200);
            response.setRequestInfo(category);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<ApiResponse> deleteCategoryById(@PathVariable Integer id){
        try{
            Category category = categoryService.deleteCategoryById(id);
            if(category == null){
                ApiResponse errorResponse = new ApiResponse("error",CategoryMessage.CATEGORY, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",CategoryMessage.DELETE_CATEGORY, 200);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse apiResponse = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
        }
    }
}
