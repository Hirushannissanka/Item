package org.example.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.Item;
import org.example.entity.ItemEntity;
import org.example.repository.ItemRepository;
import org.example.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public void addItem(Item item) {

        ItemEntity itemEntity = objectMapper.convertValue(item, ItemEntity.class);

        itemRepository.save(itemEntity);

    }

    @Override
    public List<Item> getAllItems() {
        List<ItemEntity> itemEntityList = itemRepository.findAll();
        return itemEntityList.stream()
                .map(Item->new Item(
                        Item.getId(),
                        Item.getProductId(),
                        Item.getProductName(),
                        Item.getDescription(),
                        Item.getForSale()))
                .collect(Collectors.toList());
    }

    @Override
    public Item updateItem(Item item) {
        ItemEntity itemEntity = objectMapper.convertValue(item, ItemEntity.class);
        itemRepository.save(itemEntity);
        return objectMapper.convertValue(itemEntity, Item.class);
    }

    @Override
    public String deleteItem(Item item) {
        if (itemRepository.existsById(item.getId())) {
            itemRepository.deleteById(item.getId());
            return "item has been deleted";
        }
        return "item not found ";

    }

    @Override
    public Item getByProductId(Integer id) {
        ItemEntity itemEntity = itemRepository.findByProductId(id);
        return objectMapper.convertValue(itemEntity, Item.class);
    }
}
