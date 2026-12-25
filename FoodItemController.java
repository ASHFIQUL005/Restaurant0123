package RestaurantManagementSystem;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllFoodItems() {
        return foodItemService.getAllFoodItems()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getFoodItemById(@PathVariable Long id) {
        return convertToResponse(foodItemService.getFoodItemById(id));
    }

    @PostMapping
    public ResponseEntity<?> addFoodItem(@RequestBody FoodItem foodItem) {
        try {
            FoodItem savedFoodItem = foodItemService.addFoodItem(foodItem);
            return ResponseEntity.ok(convertToResponse(savedFoodItem));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFoodItem(@PathVariable Long id) {
        try {
            foodItemService.deleteFoodItem(id);
            return ResponseEntity.ok(
                    Map.of("message", "Food item deleted successfully")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    private Map<String, Object> convertToResponse(FoodItem foodItem) {
        return Map.of(
                "id", foodItem.getId(),
                "name", foodItem.getName(),
                "price", foodItem.getPrice(),
                "available", foodItem.isAvailable(),
                "categoryId", foodItem.getCategory().getId(),
                "categoryName", foodItem.getCategory().getName()
        );
    }
}