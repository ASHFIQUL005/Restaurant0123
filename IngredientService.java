
package RestaurantManagementSystem;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    public Ingredient getIngredientById(Long id) {
        return ingredientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Ingredient not found."));
    }

    @Transactional
    public Ingredient addIngredient(Ingredient ingredient) {

        if (ingredient.getName() == null ||
                ingredient.getName().isBlank()) {
            throw new RuntimeException("Ingredient name is required.");
        }

        if (ingredient.getUnit() == null ||
                ingredient.getUnit().isBlank()) {
            throw new RuntimeException("Unit is required.");
        }

        if (ingredient.getQuantity() == null ||
                ingredient.getQuantity().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Quantity cannot be negative.");
        }

        if (ingredient.getMinLevel() == null ||
                ingredient.getMinLevel().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Minimum level cannot be negative.");
        }

        if (ingredientRepository.existsByNameIgnoreCase(
                ingredient.getName().trim())) {
            throw new RuntimeException("Ingredient already exists.");
        }

        ingredient.setName(ingredient.getName().trim());
        ingredient.setUnit(ingredient.getUnit().trim());

        return ingredientRepository.save(ingredient);
    }

    @Transactional
    public Ingredient updateStock(Long id, BigDecimal quantity) {

        if (quantity == null ||
                quantity.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Invalid stock quantity.");
        }

        Ingredient ingredient = getIngredientById(id);

        ingredient.setQuantity(quantity);

        return ingredientRepository.save(ingredient);
    }

    @Transactional
    public void deleteIngredient(Long id) {
        Ingredient ingredient = getIngredientById(id);
        ingredientRepository.delete(ingredient);
    }

    public List<Ingredient> getLowStockIngredients() {

        return ingredientRepository.findAll()
                .stream()
                .filter(ingredient ->
                        ingredient.getQuantity()
                                .compareTo(ingredient.getMinLevel()) <= 0)
                .toList();
    }
}
