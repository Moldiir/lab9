package org.example.lab9.map;

import org.example.lab9.dto.ItemDto;
import org.example.lab9.entity.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface itemMapper {

    @Mapping(target = "quantity", ignore = true)
    @Mapping(target = "manufacturer", ignore = true)
    Item toEntity(ItemDto dto);


    ItemDto toDto(Item item);

    List<ItemDto> toDtoList(List<Item> items);
}
