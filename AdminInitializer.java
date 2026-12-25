
package RestaurantManagementSystem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!userRepository.existsByUsername("admin")) {

                User admin = new User();

                admin.setName("System Administrator");
                admin.setUsername("admin");
                admin.setPassword(
                        passwordEncoder.encode("Admin@12345")
                );
                admin.setRole("ADMIN");

                userRepository.save(admin);

                System.out.println("Admin user created successfully!");

            } else {
                System.out.println("Admin user already exists!");
            }
        };
    }
}
