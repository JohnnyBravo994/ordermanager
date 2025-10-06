package com.JP.ordermanager;

import com.JP.ordermanager.entity.*;
import com.JP.ordermanager.service.*;
import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 Starting Order Manager CDI Test...");

        Weld weld = new Weld();
        WeldContainer container = weld.initialize();

        try {
            // Get services from CDI container
            UserService userService = container.select(UserService.class).get();
            ItemService itemService = container.select(ItemService.class).get();
            OrderService orderService = container.select(OrderService.class).get();

            // Test User Service - create users first
            System.out.println("Creating users...");
            User user1 = userService.createUser("John Customer", "john@email.com");
            User user2 = userService.createUser("Jane Buyer", "jane@email.com");
            System.out.println("✅ Users created: " + user1.getName() + " (ID: " + user1.getId() + "), " + user2.getName() + " (ID: " + user2.getId() + ")");

            // Test Item Service - create items
            System.out.println("Creating items...");
            Item laptop = itemService.createItem("Gaming Laptop");
            Item mouse = itemService.createItem("Wireless Mouse");
            System.out.println("✅ Items created: " + laptop.getName() + " (ID: " + laptop.getId() + "), " + mouse.getName() + " (ID: " + mouse.getId() + ")");

            // Verify IDs are set
            if (laptop.getId() == null || user1.getId() == null) {
                System.err.println("❌ ERROR: IDs are null! The entities are not being properly persisted.");
                return;
            }

            // Test Order Service with stock - use the actual IDs
            System.out.println("Creating stock movement...");
            orderService.createStockMovement(laptop.getId(), 10);
            System.out.println("Creating order...");
            Order order = orderService.createOrder(laptop.getId(), 5, user1.getId());
            System.out.println("✅ Order created - Remaining: " + order.getQuantity());

            // List all users and items
            System.out.println("📋 Total users: " + userService.getAllUsers().size());
            System.out.println("📦 Total items: " + itemService.getAllItems().size());

            System.out.println("🎉 All CDI tests completed successfully!");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            weld.shutdown();
        }
    }
}