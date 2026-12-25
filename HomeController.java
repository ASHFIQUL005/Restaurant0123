
package RestaurantManagementSystem;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
    @GetMapping("/categories")
    public String categories() {
        return "categories";
    }
    @GetMapping("/food-items")
    public String foodItems() {
        return "food-items";
    }
    @GetMapping("/customers")
    public String customers() {
        return "customers";
    }
    @GetMapping("/tables")
    public String tables() {
        return "tables";
    }
    @GetMapping("/orders")
    public String orders() {
        return "orders";
    }
    @GetMapping("/billing")
    public String billing() {
        return "billing";
    }
    @GetMapping("/inventory")
    public String inventory() {
        return "inventory";
    }
}
