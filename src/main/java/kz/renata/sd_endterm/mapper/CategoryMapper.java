package kz.renata.sd_endterm.mapper;

import kz.renata.sd_endterm.dto.CategoryDto;
import kz.renata.sd_endterm.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel="spring")
public interface CategoryMapper {
    CategoryDto toDto(Category categoryEntity);

    Category toEntity(CategoryDto categoryDto);

    List<CategoryDto> toDtoList(List<Category> categoryEntityList);
}
