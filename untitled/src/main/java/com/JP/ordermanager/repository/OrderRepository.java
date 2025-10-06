package com.JP.ordermanager.repository;

import com.JP.ordermanager.entity.Order;
import com.JP.ordermanager.entity.User;
import com.JP.ordermanager.entity.Item;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class OrderRepository {

    @Inject
    private EntityManager entityManager;

    public Order save(Order order) {
        if (order.getId() == null) {
            entityManager.persist(order);
            return order;
        } else {
            return entityManager.merge(order);
        }
    }

    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Order.class, id));
    }

    public List<Order> findAll() {
        return entityManager.createQuery("SELECT o FROM Order o", Order.class).getResultList();
    }

    public void delete(Long id) {
        findById(id).ifPresent(order -> entityManager.remove(order));
    }

    public Order update(Order order) {
        return entityManager.merge(order);
    }

    public List<Order> findIncompleteOrdersByItem(Item item) {
        return entityManager.createQuery(
                        "SELECT o FROM Order o WHERE o.item = :item AND o.quantity > 0", Order.class)
                .setParameter("item", item)
                .getResultList();
    }

    public List<Order> findByUser(User user) {
        return entityManager.createQuery("SELECT o FROM Order o WHERE o.user = :user", Order.class)
                .setParameter("user", user)
                .getResultList();
    }

}