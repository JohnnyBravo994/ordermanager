package com.JP.ordermanager.repository;

import com.JP.ordermanager.entity.Item;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ItemRepository {

    @Inject
    private EntityManager entityManager;

    public Item save(Item item) {
        if (item.getId() == null) {
            entityManager.persist(item);
            return item;
        } else {
            return entityManager.merge(item);
        }
    }

    public Optional<Item> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Item.class, id));
    }

    public List<Item> findAll() {
        return entityManager.createQuery("SELECT i FROM Item i", Item.class).getResultList();
    }

    public void delete(Long id) {
        findById(id).ifPresent(item -> entityManager.remove(item));
    }

    public Item update(Item item) {
        return entityManager.merge(item);
    }

    public Optional<Item> findByName(String name) {
        try {
            Item item = entityManager.createQuery("SELECT i FROM Item i WHERE i.name = :name", Item.class)
                    .setParameter("name", name)
                    .getSingleResult();
            return Optional.ofNullable(item);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}