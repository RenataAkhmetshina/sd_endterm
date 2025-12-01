package kz.renata.sd_endterm;

import kz.renata.sd_endterm.dto.ItemDto;
import kz.renata.sd_endterm.service.ItemService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@SpringBootTest
public class ItemServiceTest {
    @Autowired
    private ItemService itemService;

    @Test
    void getAllTest(){
        List<ItemDto> itemDtoList = itemService.getAll();

        Assertions.assertNotNull(itemDtoList);

        Assertions.assertNotEquals(0, itemDtoList.size());

        for(int i = 0; i < itemDtoList.size(); i++){
            ItemDto itemDto = itemDtoList.get(i);

            Assertions.assertNotNull(itemDto.getItemId());
            Assertions.assertNotNull(itemDto.getItemName());
            Assertions.assertNotNull(itemDto.getItemPrice());
            Assertions.assertNotNull(itemDto.getCategoryName());
        }

    }

    @Test
    void addItemTest(){
        ItemDto itemDto = ItemDto.builder()
                .itemName("laptop")
                .itemPrice(650000.0f)
                .categoryName("Electronics")
                .build();

        ItemDto createdItem = itemService.addItem(itemDto);

        Assertions.assertNotNull(createdItem);

        Assertions.assertNotNull(createdItem.getItemName());
        Assertions.assertNotNull(createdItem.getItemPrice());
        Assertions.assertNotNull(createdItem.getCategoryName());

        Assertions.assertEquals(itemDto.getItemName(), createdItem.getItemName());
        Assertions.assertEquals(itemDto.getItemPrice(), createdItem.getItemPrice());
        Assertions.assertEquals(itemDto.getCategoryName(), createdItem.getCategoryName());

        ItemDto savedItem = itemService.getById(createdItem.getItemId());

        Assertions.assertNotNull(savedItem);

        Assertions.assertEquals(createdItem.getItemId(), savedItem.getItemId());
        Assertions.assertEquals(createdItem.getItemName(), savedItem.getItemName());
        Assertions.assertEquals(createdItem.getItemPrice(), savedItem.getItemPrice());
        Assertions.assertEquals(createdItem.getCategoryName(), savedItem.getCategoryName());
    }

    @Test
    void getByIdTest() {
        Random random = new Random();

        int randomIndex = random.nextInt(itemService.getAll().size());

        Long someIndex = itemService.getAll().get(randomIndex).getItemId();

        ItemDto itemDto = itemService.getById(someIndex);

        Assertions.assertNotNull(itemDto);

        Assertions.assertNotNull(itemDto.getItemId());
        Assertions.assertNotNull(itemDto.getItemName());
        Assertions.assertNotNull(itemDto.getItemPrice());
        Assertions.assertNotNull(itemDto.getCategoryName());

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            itemService.getById(-1L);
        });
    }
    @Test
    void updateItemTest(){
        Random random = new Random();

        int randomIndex = random.nextInt(itemService.getAll().size());

        Long someIndex = itemService.getAll().get(randomIndex).getItemId();

        ItemDto item = ItemDto
                .builder()
                .itemId(someIndex)
                .itemName("laptop")
                .itemPrice(650000.0f)
                .categoryName("Electronics")
                .build();



        ItemDto updated = itemService.updateItem(item.getItemId(), item);

        Assertions.assertNotNull(updated);

        Assertions.assertNotNull(updated.getItemId());
        Assertions.assertNotNull(updated.getItemName());
        Assertions.assertNotNull(updated.getItemPrice());
        Assertions.assertNotNull(updated.getCategoryName());

        ItemDto changedItem = itemService.getById(item.getItemId());

        Assertions.assertNotNull(changedItem);

        Assertions.assertNotNull(changedItem.getItemId());
        Assertions.assertNotNull(changedItem.getItemName());
        Assertions.assertNotNull(changedItem.getItemPrice());

        Assertions.assertEquals(updated.getItemId(), changedItem.getItemId());
        Assertions.assertEquals(updated.getItemName(), changedItem.getItemName());
        Assertions.assertEquals(updated.getItemPrice(), changedItem.getItemPrice());
        Assertions.assertEquals(updated.getCategoryName(), changedItem.getCategoryName());
    }

    @Test
    void deleteItemTest(){
        Random random = new Random();
        List<ItemDto> allItems = itemService.getAll();
        int randomIndex = random.nextInt(allItems.size());
        Long someIndex = allItems.get(randomIndex).getItemId();

        Assertions.assertTrue(itemService.deleteItem(someIndex));

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            itemService.getById(someIndex);
        });
    }


}
