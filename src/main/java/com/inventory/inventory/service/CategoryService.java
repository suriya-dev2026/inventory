package com.inventory.inventory.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.DuplicateRecordException;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.Category;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.CategoryRepository;
import com.inventory.inventory.request.CategoryRequest;
import com.inventory.inventory.utility.AppUtility;


@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ActivityLogService activityLogService;

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Integer id){
        return categoryRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("category id " + id + " is not found"));
    }
    
    public boolean isExistsById(Integer id){
        return categoryRepository.existsById(id);
    }
    public Category addCategory(CategoryRequest categoryRequest) throws Exception{
        if(categoryRepository.existsByCategoryName(categoryRequest.getCategoryName())){
            throw new DuplicateRecordException("category name already exists");
        }
        Category category = new Category();
        category.setCategoryName(categoryRequest.getCategoryName());
        Category savedCategory = categoryRepository.save(category); 
        User user = AppUtility.getLoggedUser();
        String addJsonCategory = addCategoryJson(savedCategory);
        activityLogService.addActivityLog(user.getId(), "Category", "Insert", null, addJsonCategory);
        return savedCategory;
    }

    public Category updateCategory(CategoryRequest categoryRequest) throws  Exception{
        Category category = categoryRepository.findById(categoryRequest.getId()).orElseThrow(() -> new RecordNotFoundException("category id " + categoryRequest.getId() + " is not found"));
        String existingJsonCategory = addCategoryJson(category);
         if(categoryRepository.existsByCategoryName(categoryRequest.getCategoryName())){
            throw new DuplicateRecordException("category name already exists");
        }
        category.setCategoryName(categoryRequest.getCategoryName());
        // category.setStatus(categoryRequest.getStatus());
        Category updatedCategory = categoryRepository.save(category);
        User user = AppUtility.getLoggedUser();
        String updateJsonCategory = addCategoryJson(updatedCategory);
        activityLogService.addActivityLog(user.getId(), "Category", "Update", existingJsonCategory, updateJsonCategory);
        return updatedCategory;
    }

    public Category deleteCategoryById(Integer id) throws Exception{
        Category category =categoryRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("category id " + id + " is not found"));
        category.setStatus(AppConstants.INACTIVE);
        Category deleteCategory = categoryRepository.save(category);
        User user = AppUtility.getLoggedUser();
        activityLogService.addActivityLog(user.getId(), "category", "delete", null, null);
        return deleteCategory;
    }

    private String addCategoryJson(Category savedCategory){
            return "{"
            + "\"Id\":\"" + savedCategory.getId()+ "\","
            + "\"categoryName\":\"" + savedCategory.getCategoryName() + "\" "
            + "}";
    }
}
