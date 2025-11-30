package kz.renata.sd_endterm.service;

import kz.renata.sd_endterm.dto.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAll();
    ItemDto getById(Long itemId);
    ItemDto addItem(ItemDto itemDto);
    ItemDto updateItem(Long itemId, ItemDto itemDto);
    boolean deleteItem(Long itemId);
}
