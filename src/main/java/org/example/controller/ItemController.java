package org.example.controller;

import org.example.dto.Item;
import org.example.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("item")
public class ItemController {
    @Autowired
    private ItemService itemService;

    @PostMapping("save")
    public void addItem(@RequestBody Item item){

        itemService.addItem(item);
    }

    @GetMapping
    public List<Item> getItems(){
        return itemService.getAllItems();
    }
    @GetMapping("getbyproductid/{id}")
    public Item getByProductId(@PathVariable Integer id){
        return itemService.getByProductId(id);
    }

    @PutMapping
    public Item updateItem(Item item){
        return itemService.updateItem(item);
    }

    @DeleteMapping
    public String deleteItem(Item item){
        return itemService.deleteItem(item);
    }
}
