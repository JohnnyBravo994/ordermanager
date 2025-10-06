package com.JP.ordermanager.repository;

import com.JP.ordermanager.entity.StockMovement;
import com.JP.ordermanager.entity.Item;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class StockMovementRepository {

    @Inject
    private EntityManager entityManager;

    public StockMovement save(StockMovement stockMovement) {
        if (stockMovement.getId() == null) {
            entityManager.persist(stockMovement);
            return stockMovement;
        } else {
            return entityManager.merge(stockMovement);
        }
    }

    public Optional<StockMovement> findById(Long id) {
        return Optional.ofNullable(entityManager.find(StockMovement.class, id));
    }

    public List<StockMovement> findAll() {
        return entityManager.createQuery("SELECT sm FROM StockMovement sm", StockMovement.class).getResultList();
    }

    public void delete(Long id) {
        findById(id).ifPresent(stockMovement -> entityManager.remove(stockMovement));
    }

    public StockMovement update(StockMovement stockMovement) {
        return entityManager.merge(stockMovement);
    }

    public List<StockMovement> findAvailableStockByItem(Item item) {
        return entityManager.createQuery(
                        "SELECT sm FROM StockMovement sm WHERE sm.item = :item AND sm.quantity > 0", StockMovement.class)
                .setParameter("item", item)
                .getResultList();
    }

    public List<StockMovement> findByItem(Item item) {
        return entityManager.createQuery("SELECT sm FROM StockMovement sm WHERE sm.item = :item", StockMovement.class)
                .setParameter("item", item)
                .getResultList();
    }
}