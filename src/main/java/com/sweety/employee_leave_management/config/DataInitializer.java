package com.sweety.employee_leave_management.config;

import com.sweety.employee_leave_management.entity.User;
import com.sweety.employee_leave_management.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeUsers(UserRepository userRepository) {

        return args -> {

            if (userRepository.findByEmail("priya@gmail.com").isEmpty()) {

                User employee = new User();

                employee.setEmail("priya@gmail.com");
                employee.setPassword("password123");
                employee.setRole("EMPLOYEE");

                userRepository.save(employee);
            }

            if (userRepository.findByEmail("hr@gmail.com").isEmpty()) {

                User hr = new User();

                hr.setEmail("hr@gmail.com");
                hr.setPassword("hr123");
                hr.setRole("HR");

                userRepository.save(hr);
            }
        };
    }
}