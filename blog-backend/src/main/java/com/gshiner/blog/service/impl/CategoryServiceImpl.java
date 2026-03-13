package com.gshiner.blog.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gshiner.blog.entity.Category;
import com.gshiner.blog.mapper.CategoryMapper;
import com.gshiner.blog.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {
    
    @Override
    public List<Category> getAllCategories() {
        return this.list();
    }
    
    @Override
    public Category createCategory(Category category) {
        this.save(category);
        return category;
    }
    
    @Override
    public Category updateCategory(Long id, Category category) {
        category.setId(id);
        this.updateById(category);
        return category;
    }
    
    @Override
    public void deleteCategory(Long id) {
        this.removeById(id);
    }
}
