package kz.renata.sd_endterm;

import kz.renata.sd_endterm.dto.ItemDto;
import kz.renata.sd_endterm.mapper.CategoryMapper;
import kz.renata.sd_endterm.mapper.ItemMapper;
import kz.renata.sd_endterm.model.Category;
import kz.renata.sd_endterm.model.Item;
import kz.renata.sd_endterm.repository.ItemRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class ItemMapperTest {
    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    void convertEntityToDtoTest(){
        Category category = new Category(1L, "Furniture");
        Item item = new Item(1L, "Table", 40000.0f ,category, null);

        ItemDto itemDto = itemMapper.toDto(item);

        Assertions.assertNotNull(itemDto);

        Assertions.assertNotNull(itemDto.getItemId());
        Assertions.assertNotNull(itemDto.getItemName());
        Assertions.assertNotNull(itemDto.getItemPrice());
        Assertions.assertNotNull(itemDto.getCategoryName());


        Assertions.assertEquals(item.getItemId(), itemDto.getItemId());
        Assertions.assertEquals(item.getItemName(), itemDto.getItemName());
        Assertions.assertEquals(item.getItemPrice(), itemDto.getItemPrice());
        Assertions.assertEquals(item.getCategory().getCategoryName(), itemDto.getCategoryName());
    }

    @Test
    void convertDtoToEntityTest(){
        ItemDto dto = ItemDto.builder()
                .itemId(1L)
                .itemName("earphones")
                .itemPrice(40000.0f)
                .categoryName("Electronics")
                .build();


        Item item = itemMapper.toEntity(dto);

        Assertions.assertNotNull(item);

        Assertions.assertNotNull(item.getItemId());
        Assertions.assertNotNull(item.getItemName());
        Assertions.assertNotNull(item.getItemPrice());
        Assertions.assertNotNull(item.getCategory().getCategoryName());

        Assertions.assertEquals(dto.getItemId(), item.getItemId());
        Assertions.assertEquals(dto.getItemName(), item.getItemName());
        Assertions.assertEquals(dto.getItemPrice(), item.getItemPrice());
        Assertions.assertEquals(dto.getCategoryName(), item.getCategory().getCategoryName());
    }

    @Test
    void convertEntityListToDtoList(){

        Category category = new Category(1L, "Electronics");


        List<Item> entityList = new ArrayList<>();
        entityList.add(new Item(1L, "Earphones", 40000.0f ,category, null));

        List<ItemDto> dtos = itemMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtos);

        Assertions.assertNotEquals(0, dtos.size());

        Assertions.assertEquals(entityList.size(), dtos.size());

        for(int i = 0 ; i< entityList.size(); i++){
            Item item = entityList.get(i);

            ItemDto itemDto = itemMapper.toDto(item);
            Assertions.assertNotNull(itemDto);

            Assertions.assertNotNull(itemDto.getItemId());
            Assertions.assertNotNull(itemDto.getItemName());
            Assertions.assertNotNull(itemDto.getItemPrice());
            Assertions.assertNotNull(itemDto.getCategoryName());


            Assertions.assertEquals(item.getItemId(), itemDto.getItemId());
            Assertions.assertEquals(item.getItemName(), itemDto.getItemName());
            Assertions.assertEquals(item.getItemPrice(), itemDto.getItemPrice());
            Assertions.assertEquals(item.getCategory().getCategoryName(), itemDto.getCategoryName());


        }



    }
}
