package org.example.lab9.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab9.dto.ItemDto;
import org.example.lab9.service.ItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("api/item")
public class ItemRestController {
    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<?> getItems() {
        List<ItemDto> items = itemService.getItems();
        if (items.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(items, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getItem(@PathVariable("id") Long id) {
        ItemDto item  = itemService.getItem(id);
        if (item == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(item);
    }

    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody ItemDto itemDto) {
        ItemDto Dto = itemService.addItem(itemDto);
        return new ResponseEntity<>(Dto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(@RequestBody ItemDto itemDto,
                                           @PathVariable("id") Long id) {
        ItemDto Dto = itemService.updateItem(itemDto, id);
        if (Dto == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(Dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable("id") Long id) {
        boolean result = itemService.deleteItem(id);
        if (result) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
