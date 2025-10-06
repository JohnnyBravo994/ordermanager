package com.JP.ordermanager.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stockmovement")
public class StockMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime creationDate;
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    // Constructors
    public StockMovement() {
        this.creationDate = LocalDateTime.now();
    }

    public StockMovement(Item item, Integer quantity) {
        this.creationDate = LocalDateTime.now();
        this.item = item;
        this.quantity = quantity;
    }

    // Getters and setters
    public Long getId() { return id; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
}