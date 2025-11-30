package kz.renata.sd_endterm.mapper;

import kz.renata.sd_endterm.dto.ItemDto;
import kz.renata.sd_endterm.model.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "category.categoryName", target = "categoryName")
    ItemDto toDto(Item item);

    @Mapping(target = "itemId", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "customers", ignore = true)
    Item toEntity(ItemDto itemDto);

    List<ItemDto> toDtoList(List<Item> itemEntityList);
}
