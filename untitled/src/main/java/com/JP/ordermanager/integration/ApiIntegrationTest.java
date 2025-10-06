package com.JP.ordermanager.integration;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class ApiIntegrationTest {

    private static final String BASE_URL = "http://localhost:8080/ordermanager/api";
    private Client client = ClientBuilder.newClient();

    public void testCompleteOrderFlow() {
        System.out.println("🚀 Starting integration test...");

        // 1. Create user
        String userJson = "{\"name\":\"Test User\",\"email\":\"test@email.com\"}";
        Response userResponse = client.target(BASE_URL + "/users")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(userJson));

        System.out.println("User created: " + userResponse.getStatus());

        // 2. Create item
        String itemJson = "{\"name\":\"Test Item\"}";
        Response itemResponse = client.target(BASE_URL + "/items")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(itemJson));

        System.out.println("Item created: " + itemResponse.getStatus());

        // 3. Add stock
        String stockJson = "{\"itemId\":1,\"quantity\":10}";
        Response stockResponse = client.target(BASE_URL + "/stock/movements")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(stockJson));

        System.out.println("Stock added: " + stockResponse.getStatus());

        // 4. Create order
        String orderJson = "{\"itemId\":1,\"quantity\":5,\"userId\":1}";
        Response orderResponse = client.target(BASE_URL + "/orders")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(orderJson));

        System.out.println("Order created: " + orderResponse.getStatus());

        // 5. Check order status
        Response statusResponse = client.target(BASE_URL + "/orders/1/status")
                .request(MediaType.APPLICATION_JSON)
                .get();

        System.out.println("Order status: " + statusResponse.readEntity(String.class));

        client.close();
        System.out.println("✅ Integration test completed!");
    }

    public static void main(String[] args) {
        new ApiIntegrationTest().testCompleteOrderFlow();
    }
}