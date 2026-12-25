
package RestaurantManagementSystem;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllPayments() {
        return paymentService.getAllPayments()
                .stream()
                .map(payment -> Map.<String, Object>of(
                        "id", payment.getId(),
                        "orderId", payment.getOrder().getId(),
                        "subtotal", payment.getSubtotal(),
                        "vat", payment.getVat(),
                        "discount", payment.getDiscount(),
                        "total", payment.getTotal(),
                        "method", payment.getMethod(),
                        "paidAt", payment.getPaidAt()
                ))
                .toList();
    }

    @PostMapping
    public Map<String, Object> createPayment(
            @RequestBody Map<String, String> data) {

        Long orderId = Long.valueOf(data.get("orderId"));
        BigDecimal vatPercent = new BigDecimal(data.get("vatPercent"));
        BigDecimal discount = new BigDecimal(data.get("discount"));
        String method = data.get("method");

        Payment payment = paymentService.createPayment(
                orderId, vatPercent, discount, method
        );

        return Map.of(
                "message", "Payment completed successfully.",
                "paymentId", payment.getId(),
                "orderId", payment.getOrder().getId(),
                "subtotal", payment.getSubtotal(),
                "vat", payment.getVat(),
                "discount", payment.getDiscount(),
                "total", payment.getTotal(),
                "method", payment.getMethod()
        );
    }
}
