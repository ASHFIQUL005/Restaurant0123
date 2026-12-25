package RestaurantManagementSystem;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final DiningTableRepository diningTableRepository;
    private final CustomerRepository customerRepository;
    private final FoodItemRepository foodItemRepository;
    private final UserRepository userRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            DiningTableRepository diningTableRepository,
            CustomerRepository customerRepository,
            FoodItemRepository foodItemRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.diningTableRepository = diningTableRepository;
        this.customerRepository = customerRepository;
        this.foodItemRepository = foodItemRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Order createOrder(Long tableId, Long customerId,
                             Long userId, Long foodItemId, Integer qty) {

        if (qty == null || qty <= 0) {
            throw new RuntimeException("Quantity must be greater than zero.");
        }

        DiningTable table = diningTableRepository.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found."));

        if (!"AVAILABLE".equalsIgnoreCase(table.getStatus())) {
            throw new RuntimeException("This table is not available.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found."));

        FoodItem foodItem = foodItemRepository.findById(foodItemId)
                .orElseThrow(() -> new RuntimeException("Food item not found."));

        if (!foodItem.isAvailable()) {
            throw new RuntimeException("Food item is not available.");
        }

        Order order = new Order();
        order.setDiningTable(table);
        order.setUser(user);
        order.setStatus("PENDING");

        if (customerId != null) {
            Customer customer = customerRepository.findById(customerId)
                    .orElseThrow(() -> new RuntimeException("Customer not found."));
            order.setCustomer(customer);
        }

        Order savedOrder = orderRepository.save(order);

        OrderItem item = new OrderItem();
        item.setOrder(savedOrder);
        item.setFoodItem(foodItem);
        item.setQty(qty);
        item.setUnitPrice(foodItem.getPrice());

        orderItemRepository.save(item);

        table.setStatus("OCCUPIED");
        diningTableRepository.save(table);

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, String status) {

        if (!List.of("PENDING", "COOKING", "SERVED").contains(status)) {
            throw new RuntimeException("Invalid order status.");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found."));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}