package kz.renata.sd_endterm.service.Impl;

import kz.renata.sd_endterm.dto.CategoryDto;
import kz.renata.sd_endterm.mapper.CategoryMapper;
import kz.renata.sd_endterm.model.Category;
import kz.renata.sd_endterm.repository.CategoryRepository;
import kz.renata.sd_endterm.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryDto> getAll(){
        List<Category> categoryEntityList = categoryRepository.findAll();
        return categoryMapper.toDtoList(categoryEntityList);
    }

    @Override
    public CategoryDto getById(Long categoryId){
        Category categoryEntity = categoryRepository.findById(categoryId).orElseThrow();
        return categoryMapper.toDto(categoryEntity);
    }

    @Override
    public CategoryDto addCategory(CategoryDto categoryDto){
        Category categoryEntity = categoryMapper.toEntity(categoryDto);
        Category savedCategory = categoryRepository.save(categoryEntity);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public CategoryDto updateCategory(Long categoryId, CategoryDto categoryDto){
        Category updatedCategory = categoryRepository.findById(categoryId).orElseThrow();

        updatedCategory.setCategoryName(categoryDto.getCategoryName());

        Category savedCategory = categoryRepository.save(updatedCategory);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public boolean deleteCategory(Long categoryId) {
        categoryRepository.deleteById(categoryId);
        return true;
    }
}

