package RestaurantManagementSystem;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer addCustomer(Customer customer) {

        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new RuntimeException("Customer name is required.");
        }

        if (customer.getPhone() == null || customer.getPhone().isBlank()) {
            throw new RuntimeException("Customer phone is required.");
        }

        if (customerRepository.existsByPhone(customer.getPhone())) {
            throw new RuntimeException("This phone number already exists.");
        }

        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {

        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found.");
        }

        customerRepository.deleteById(id);
    }
}