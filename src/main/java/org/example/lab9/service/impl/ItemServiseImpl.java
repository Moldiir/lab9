package org.example.lab9.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.lab9.dto.ItemDto;
import org.example.lab9.entity.Item;
import org.example.lab9.map.itemMapper;
import org.example.lab9.repository.ItemRepository;
import org.example.lab9.service.ItemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiseImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final itemMapper itemMapper;

    @Override
    public List<ItemDto> getItems(){
        List<Item> items =itemRepository.findAll();
        return itemMapper.toDtoList(items);
    }

    @Override
    public ItemDto getItem(Long id){
        Item item = itemRepository.findById(id).orElse(null);
        if (item == null){
            return null;
        }return itemMapper.toDto(item);
    }

    @Override
    public ItemDto addItem(ItemDto itemDto){
        Item item = itemMapper.toEntity(itemDto);
        item.setId(null);
        Item saved = itemRepository.save(item);
        return itemMapper.toDto(saved);
    }

    @Override
    public ItemDto updateItem(ItemDto itemDto, Long id){
        Item item = itemRepository.findById(id).orElse(null);
        if (item == null) return null;

        if (itemDto.getName() != null) {
            item.setName(itemDto.getName());
        }
        if (itemDto.getPrice()!= null){
            item.setPrice(item.getPrice());
        }


        Item saved = itemRepository.save(item);
        return itemMapper.toDto(saved);
    }

    @Override
    public boolean deleteItem(Long id){
        if (!itemRepository.existsById(id)){
            return false;
        }itemRepository.deleteById(id);
        return true;
    }
}
