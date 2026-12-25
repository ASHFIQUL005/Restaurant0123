
package RestaurantManagementSystem;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final DiningTableRepository diningTableRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            DiningTableRepository diningTableRepository) {

        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.diningTableRepository = diningTableRepository;
    }

    @Transactional
    public Payment createPayment(
            Long orderId,
            BigDecimal vatPercent,
            BigDecimal discount,
            String method) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found."));

        if (!"SERVED".equals(order.getStatus())) {
            throw new RuntimeException("Only served orders can be paid.");
        }

        if (paymentRepository.existsByOrderId(orderId)) {
            throw new RuntimeException("Payment already completed.");
        }

        if (vatPercent == null || vatPercent.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Invalid VAT percentage.");
        }

        if (discount == null || discount.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Invalid discount.");
        }

        if (method == null || !List.of("CASH", "CARD", "MOBILE BANKING")
                .contains(method.toUpperCase())) {
            throw new RuntimeException("Invalid payment method.");
        }

        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);

        if (items.isEmpty()) {
            throw new RuntimeException("No food items found in this order.");
        }

        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderItem item : items) {
            BigDecimal itemTotal = item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQty()));

            subtotal = subtotal.add(itemTotal);
        }

        subtotal = subtotal.setScale(2, RoundingMode.HALF_UP);

        BigDecimal vat = subtotal.multiply(vatPercent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal total = subtotal.add(vat).subtract(discount);

        if (total.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Discount cannot exceed subtotal plus VAT.");
        }

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setSubtotal(subtotal);
        payment.setVat(vat);
        payment.setDiscount(discount);
        payment.setTotal(total);
        payment.setMethod(method.toUpperCase());

        Payment savedPayment = paymentRepository.save(payment);

        order.setStatus("PAID");
        orderRepository.save(order);

        DiningTable table = order.getDiningTable();
        table.setStatus("AVAILABLE");
        diningTableRepository.save(table);

        return savedPayment;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}
