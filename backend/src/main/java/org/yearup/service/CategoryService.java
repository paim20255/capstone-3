package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        // get all categories
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId) {
        // get category by id
        return categoryRepository.findById(categoryId)
                .orElse(null);
    }

    public Category create(Category category) {
        // create a new category

        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category) {
        Category existing = categoryRepository.findById(categoryId).orElse(null);
        if (existing == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        // update category and return the updated category
        return categoryRepository.save(existing);
    }

    public void delete(int categoryId)
    {
        // delete category
        categoryRepository.deleteById(categoryId);
    }
}
