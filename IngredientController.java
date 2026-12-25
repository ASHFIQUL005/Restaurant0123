
package RestaurantManagementSystem;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {

    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllIngredients() {

        return ingredientService.getAllIngredients()
                .stream()
                .map(ingredient -> Map.<String, Object>of(
                        "id", ingredient.getId(),
                        "name", ingredient.getName(),
                        "quantity", ingredient.getQuantity(),
                        "unit", ingredient.getUnit(),
                        "minLevel", ingredient.getMinLevel(),
                        "lowStock",
                        ingredient.getQuantity()
                                .compareTo(ingredient.getMinLevel()) <= 0
                ))
                .toList();
    }

    @GetMapping("/low-stock")
    public List<Map<String, Object>> getLowStockIngredients() {

        return ingredientService.getLowStockIngredients()
                .stream()
                .map(ingredient -> Map.<String, Object>of(
                        "id", ingredient.getId(),
                        "name", ingredient.getName(),
                        "quantity", ingredient.getQuantity(),
                        "unit", ingredient.getUnit(),
                        "minLevel", ingredient.getMinLevel()
                ))
                .toList();
    }

    @PostMapping
    public Map<String, Object> addIngredient(
            @RequestBody Ingredient ingredient) {

        Ingredient saved = ingredientService.addIngredient(ingredient);

        return Map.of(
                "message", "Ingredient added successfully.",
                "id", saved.getId(),
                "name", saved.getName()
        );
    }

    @PutMapping("/{id}/stock")
    public Map<String, Object> updateStock(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> data) {

        Ingredient updated = ingredientService.updateStock(
                id, data.get("quantity")
        );

        return Map.of(
                "message", "Stock updated successfully.",
                "id", updated.getId(),
                "name", updated.getName(),
                "quantity", updated.getQuantity(),
                "unit", updated.getUnit()
        );
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteIngredient(@PathVariable Long id) {

        ingredientService.deleteIngredient(id);

        return Map.of(
                "message", "Ingredient deleted successfully."
        );
    }
}
