
package RestaurantManagementSystem;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    boolean existsByNameIgnoreCase(String name);

    Optional<Ingredient> findByNameIgnoreCase(String name);
}
