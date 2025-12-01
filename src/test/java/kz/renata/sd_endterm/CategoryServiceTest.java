package kz.renata.sd_endterm;

import kz.renata.sd_endterm.dto.CategoryDto;
import kz.renata.sd_endterm.service.CategoryService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@SpringBootTest
public class CategoryServiceTest {
    @Autowired
    private CategoryService categoryService;

    @Test
    void getAllTest() {
        List<CategoryDto> categoryDtoList = categoryService.getAll();

        Assertions.assertNotNull(categoryDtoList);
        Assertions.assertNotEquals(0, categoryDtoList.size());

        for (int i = 0; i < categoryDtoList.size(); i++) {
            CategoryDto categoryDto = categoryDtoList.get(i);

            Assertions.assertNotNull(categoryDto.getCategoryId());
            Assertions.assertNotNull(categoryDto.getCategoryName());
        }
    }

    @Test
    void getByIdTest() {
        Random random = new Random();
        List<CategoryDto> allCategories = categoryService.getAll();
        int randomIndex = random.nextInt(allCategories.size());
        Long someId = allCategories.get(randomIndex).getCategoryId();

        CategoryDto categoryDto = categoryService.getById(someId);

        Assertions.assertNotNull(categoryDto);
        Assertions.assertNotNull(categoryDto.getCategoryId());
        Assertions.assertNotNull(categoryDto.getCategoryName());

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            categoryService.getById(-1L);
        });
    }

    @Test
    void addCategoryTest() {
        CategoryDto categoryDto = CategoryDto.builder()
                .categoryName("Electronics")
                .build();

        CategoryDto createdCategory = categoryService.addCategory(categoryDto);

        Assertions.assertNotNull(createdCategory);
        Assertions.assertNotNull(createdCategory.getCategoryId());
        Assertions.assertNotNull(createdCategory.getCategoryName());

        Assertions.assertEquals(categoryDto.getCategoryName(), createdCategory.getCategoryName());

        CategoryDto savedCategory = categoryService.getById(createdCategory.getCategoryId());

        Assertions.assertNotNull(savedCategory);
        Assertions.assertEquals(createdCategory.getCategoryId(), savedCategory.getCategoryId());
        Assertions.assertEquals(createdCategory.getCategoryName(), savedCategory.getCategoryName());
    }

    @Test
    void updateCategoryTest() {
        Random random = new Random();
        List<CategoryDto> allCategories = categoryService.getAll();
        int randomIndex = random.nextInt(allCategories.size());
        Long someId = allCategories.get(randomIndex).getCategoryId();

        CategoryDto category = CategoryDto.builder()
                .categoryId(someId)
                .categoryName("Electronics")
                .build();

        CategoryDto updated = categoryService.updateCategory(category.getCategoryId(), category);

        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getCategoryId());
        Assertions.assertNotNull(updated.getCategoryName());

        CategoryDto changedCategory = categoryService.getById(category.getCategoryId());

        Assertions.assertNotNull(changedCategory);
        Assertions.assertEquals(updated.getCategoryId(), changedCategory.getCategoryId());
        Assertions.assertEquals(updated.getCategoryName(), changedCategory.getCategoryName());
    }

    @Test
    void deleteCategoryTest() {
        Random random = new Random();
        List<CategoryDto> allCategories = categoryService.getAll();
        int randomIndex = random.nextInt(allCategories.size());
        Long someId = allCategories.get(randomIndex).getCategoryId();

        Assertions.assertTrue(categoryService.deleteCategory(someId));

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            categoryService.getById(someId);
        });
    }
}
