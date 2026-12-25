
package RestaurantManagementSystem;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DiningTableRepository extends JpaRepository<DiningTable, Long> {

    boolean existsByTableNo(Integer tableNo);

}
