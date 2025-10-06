package com.JP.ordermanager.service;

import com.JP.ordermanager.entity.*;
import com.JP.ordermanager.repository.*;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class OrderService {

    @Inject
    private OrderRepository orderRepository;

    @Inject
    private StockMovementRepository stockMovementRepository;

    @Inject
    private ItemRepository itemRepository;

    @Inject
    private UserRepository userRepository;

    @Inject
    private EmailService emailService;

    @Inject
    private EntityManager entityManager;

    public Order createOrder(Long itemId, Integer quantity, Long userId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + itemId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Order order = new Order(item, quantity, user);
        orderRepository.save(order);

        tryFulfillOrder(order);

        return order;
    }

    public void tryFulfillOrder(Order order) {
        if (order.getQuantity() <= 0) {
            return;
        }

        List<StockMovement> availableStock = stockMovementRepository.findAvailableStockByItem(order.getItem());
        int remainingQuantity = order.getQuantity();

        List<StockMovement> usedStockMovements = new ArrayList<>();

        for (StockMovement stock : availableStock) {
            if (remainingQuantity <= 0) break;

            int quantityToUse = Math.min(remainingQuantity, stock.getQuantity());

            stock.setQuantity(stock.getQuantity() - quantityToUse);
            stockMovementRepository.update(stock);

            remainingQuantity -= quantityToUse;
            usedStockMovements.add(stock);

            System.out.println("📦 Used " + quantityToUse + " from stock movement " + stock.getId() +
                    " for order " + order.getId());
        }

        order.setQuantity(remainingQuantity);
        orderRepository.update(order);

        if (remainingQuantity == 0) {
            sendOrderCompleteNotification(order, usedStockMovements);
            System.out.println("🎉 Order " + order.getId() + " completed!");
        } else {
            System.out.println("⏳ Order " + order.getId() + " partially fulfilled. Remaining: " + remainingQuantity);
        }
    }

    public StockMovement createStockMovement(Long itemId, Integer quantity) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + itemId));

        StockMovement stockMovement = new StockMovement(item, quantity);
        stockMovementRepository.save(stockMovement);

        fulfillPendingOrdersWithNewStock(item);

        return stockMovement;
    }

    private void fulfillPendingOrdersWithNewStock(Item item) {
        List<Order> incompleteOrders = orderRepository.findIncompleteOrdersByItem(item);

        for (Order order : incompleteOrders) {
            tryFulfillOrder(order);
        }
    }

    private void sendOrderCompleteNotification(Order order, List<StockMovement> usedStockMovements) {
        try {
            String subject = "Order Completed - Order #" + order.getId();
            String message = "Dear " + order.getUser().getName() + ",\n\n" +
                    "Your order for " + order.getItem().getName() + " has been completed and is ready for shipment.\n" +
                    "Order Date: " + order.getCreationDate() + "\n" +
                    "Used stock movements: " + usedStockMovements.size() + "\n\n" +
                    "Thank you for your business!";

            emailService.sendEmail(order.getUser().getEmail(), subject, message);
            System.out.println("📧 Email sent to: " + order.getUser().getEmail());

        } catch (Exception e) {
            System.err.println("❌ Failed to send email for order " + order.getId() + ": " + e.getMessage());
        }
    }

    public String getOrderCompletionStatus(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        int originalQuantity = order.getQuantity() + 5; // Simplified for demo
        int fulfilledQuantity = originalQuantity - order.getQuantity();
        double completionPercentage = (fulfilledQuantity * 100.0) / originalQuantity;

        return String.format("Order #%d: %d/%d fulfilled (%.1f%%)",
                orderId, fulfilledQuantity, originalQuantity, completionPercentage);
    }
}