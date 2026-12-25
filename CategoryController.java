
package RestaurantManagementSystem;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        if (category.getName() == null ||
                category.getName().isBlank()) {
            throw new IllegalArgumentException("Category name is required!");
        }

        if (categoryRepositoryExists(category.getName())) {
            throw new IllegalArgumentException("Category already exists!");
        }

        return categoryService.saveCategory(category);
    }

    private boolean categoryRepositoryExists(String name) {
        return categoryService.getAllCategories()
                .stream()
                .anyMatch(category -> category.getName().equalsIgnoreCase(name));
    }

    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "Category deleted successfully!";
    }
}
