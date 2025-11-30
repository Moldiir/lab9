package org.example.lab9.service;

import org.example.lab9.dto.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto>getItems();
    ItemDto getItem(Long id);
    ItemDto addItem(ItemDto itemDto);
    ItemDto updateItem(ItemDto itemDto,Long id);
    boolean deleteItem(Long id);
}
