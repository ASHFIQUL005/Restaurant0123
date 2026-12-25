package RestaurantManagementSystem;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllOrders() {
        return orderService.getAllOrders()
                .stream()
                .map(order -> Map.<String, Object>of(
                        "id", order.getId(),
                        "tableId", order.getDiningTable().getId(),
                        "tableNo", order.getDiningTable().getTableNo(),
                        "customerName", order.getCustomer() == null
                                ? "Walk-in Customer"
                                : order.getCustomer().getName(),
                        "status", order.getStatus(),
                        "createdAt", order.getCreatedAt()
                ))
                .toList();
    }

    @PostMapping
    public Map<String, Object> createOrder(@RequestBody Map<String, Object> data) {

        Long tableId = Long.valueOf(data.get("tableId").toString());
        Long userId = Long.valueOf(data.get("userId").toString());
        Long foodItemId = Long.valueOf(data.get("foodItemId").toString());
        Integer qty = Integer.valueOf(data.get("qty").toString());

        Long customerId = data.get("customerId") == null
                || data.get("customerId").toString().isBlank()
                ? null
                : Long.valueOf(data.get("customerId").toString());

        Order order = orderService.createOrder(
                tableId, customerId, userId, foodItemId, qty
        );

        return Map.of(
                "message", "Order created successfully.",
                "orderId", order.getId(),
                "status", order.getStatus()
        );
    }

    @PutMapping("/{id}/status")
    public Map<String, Object> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> data) {

        Order order = orderService.updateOrderStatus(id, data.get("status"));

        return Map.of(
                "message", "Order status updated.",
                "orderId", order.getId(),
                "status", order.getStatus()
        );
    }
}