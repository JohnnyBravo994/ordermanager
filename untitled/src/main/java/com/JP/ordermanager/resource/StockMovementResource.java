package com.JP.ordermanager.resource;

import com.JP.ordermanager.entity.StockMovement;
import com.JP.ordermanager.service.OrderService;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/stock")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StockMovementResource {

    @Inject
    private OrderService orderService;

    @POST
    @Path("/movements")
    public Response createStockMovement(CreateStockMovementRequest request) {
        try {
            StockMovement stockMovement = orderService.createStockMovement(request.getItemId(), request.getQuantity());
            return Response.status(Response.Status.CREATED).entity(stockMovement).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse("Error creating stock movement: " + e.getMessage()))
                    .build();
        }
    }

    public static class CreateStockMovementRequest {
        private Long itemId;
        private Integer quantity;

        public Long getItemId() { return itemId; }
        public void setItemId(Long itemId) { this.itemId = itemId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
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