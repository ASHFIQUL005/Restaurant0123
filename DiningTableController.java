
package RestaurantManagementSystem;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tables")
public class DiningTableController {

    private final DiningTableService diningTableService;

    public DiningTableController(DiningTableService diningTableService) {
        this.diningTableService = diningTableService;
    }

    @GetMapping
    public List<DiningTable> getAllTables() {
        return diningTableService.getAllTables();
    }

    @PostMapping
    public ResponseEntity<?> addTable(@RequestBody DiningTable diningTable) {
        try {
            DiningTable savedTable = diningTableService.addTable(diningTable);

            return ResponseEntity.ok(Map.of(
                    "message", "Table added successfully.",
                    "id", savedTable.getId(),
                    "tableNo", savedTable.getTableNo(),
                    "seats", savedTable.getSeats(),
                    "status", savedTable.getStatus()
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage())
            );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTable(@PathVariable Long id) {
        try {
            diningTableService.deleteTable(id);

            return ResponseEntity.ok(
                    Map.of("message", "Table deleted successfully.")
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage())
            );
        }
    }
}
