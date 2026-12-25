
package RestaurantManagementSystem;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DiningTableService {

    private final DiningTableRepository diningTableRepository;

    public DiningTableService(DiningTableRepository diningTableRepository) {
        this.diningTableRepository = diningTableRepository;
    }

    public List<DiningTable> getAllTables() {
        return diningTableRepository.findAll();
    }

    public DiningTable addTable(DiningTable diningTable) {

        if (diningTable.getTableNo() == null || diningTable.getTableNo() <= 0) {
            throw new RuntimeException("Valid table number is required.");
        }

        if (diningTable.getSeats() == null || diningTable.getSeats() <= 0) {
            throw new RuntimeException("Number of seats must be greater than zero.");
        }

        if (diningTableRepository.existsByTableNo(diningTable.getTableNo())) {
            throw new RuntimeException("This table number already exists.");
        }

        diningTable.setStatus("AVAILABLE");

        return diningTableRepository.save(diningTable);
    }

    public void deleteTable(Long id) {

        if (!diningTableRepository.existsById(id)) {
            throw new RuntimeException("Table not found.");
        }

        diningTableRepository.deleteById(id);
    }
}
