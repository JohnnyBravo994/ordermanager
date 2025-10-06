package com.JP.ordermanager.service;

import com.JP.ordermanager.entity.Item;
import com.JP.ordermanager.repository.ItemRepository;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ItemService {

    @Inject
    private ItemRepository itemRepository;

    @Inject
    private EntityManager entityManager;

    public Item createItem(String name) {
        System.out.println("Creating item: " + name);
        Item item = new Item(name);
        Item savedItem = itemRepository.save(item);
        // Remove the flush() call
        System.out.println("Item created with ID: " + savedItem.getId());
        return savedItem;
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Optional<Item> getItemById(Long id) {
        System.out.println("Looking for item with ID: " + id);
        Optional<Item> item = itemRepository.findById(id);
        System.out.println("Item found: " + item.isPresent());
        return item;
    }

    public Item updateItem(Long id, String name) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));
        item.setName(name);
        return itemRepository.update(item);
    }

    public void deleteItem(Long id) {
        itemRepository.delete(id);
    }
}