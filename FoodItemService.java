package RestaurantManagementSystem;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;
    private final CategoryRepository categoryRepository;

    public FoodItemService(
            FoodItemRepository foodItemRepository,
            CategoryRepository categoryRepository) {
        this.foodItemRepository = foodItemRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public FoodItem getFoodItemById(Long id) {
        return foodItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food item not found"));
    }

    public FoodItem addFoodItem(FoodItem foodItem) {

        if (foodItem.getName() == null || foodItem.getName().isBlank()) {
            throw new RuntimeException("Food item name is required");
        }

        if (foodItem.getPrice() == null || foodItem.getPrice().signum() <= 0) {
            throw new RuntimeException("Price must be greater than zero");
        }

        if (foodItem.getCategory() == null ||
                foodItem.getCategory().getId() == null) {
            throw new RuntimeException("Please select a category");
        }

        Long categoryId = foodItem.getCategory().getId();

        var category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        foodItem.setCategory(category);

        return foodItemRepository.save(foodItem);
    }

    public void deleteFoodItem(Long id) {
        if (!foodItemRepository.existsById(id)) {
            throw new RuntimeException("Food item not found");
        }

        foodItemRepository.deleteById(id);
    }
}