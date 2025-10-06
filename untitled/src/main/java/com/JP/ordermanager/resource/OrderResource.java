package com.JP.ordermanager.resource;

import com.JP.ordermanager.entity.Order;
import com.JP.ordermanager.repository.OrderRepository;
import com.JP.ordermanager.service.OrderService;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    private OrderService orderService;

    @Inject
    private OrderRepository orderRepository;

    @GET
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getOrderById(@PathParam("id") Long id) {
        try {
            String status = orderService.getOrderCompletionStatus(id);
            return Response.ok().entity("{\"status\": \"" + status + "\"}").build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Order not found: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    @POST
    public Response createOrder(CreateOrderRequest request) {
        try {
            Order order = orderService.createOrder(request.getItemId(), request.getQuantity(), request.getUserId());
            return Response.status(Response.Status.CREATED).entity(order).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Error creating order: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    @GET
    @Path("/{id}/status")
    public Response getOrderStatus(@PathParam("id") Long id) {
        try {
            String status = orderService.getOrderCompletionStatus(id);
            return Response.ok().entity(new StatusResponse(status)).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse("Order not found: " + e.getMessage()))
                    .build();
        }
    }

    public static class CreateOrderRequest {
        private Long itemId;
        private Integer quantity;
        private Long userId;

        public Long getItemId() { return itemId; }
        public void setItemId(Long itemId) { this.itemId = itemId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
    }

    public static class StatusResponse {
        private String status;

        public StatusResponse() {}

        public StatusResponse(String status) {
            this.status = status;
        }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public static class ErrorResponse {
        private String error;

        public ErrorResponse() {}

        public ErrorResponse(String error) {
            this.error = error;
        }

        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
    }
}