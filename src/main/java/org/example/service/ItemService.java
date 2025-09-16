package org.example.service;

import org.example.dto.Item;

import java.util.List;

public interface ItemService {
    void addItem(Item item);

    List<Item> getAllItems();

    Item updateItem(Item item);

    String deleteItem(Item item);

    Item getByProductId(Integer id);


}
