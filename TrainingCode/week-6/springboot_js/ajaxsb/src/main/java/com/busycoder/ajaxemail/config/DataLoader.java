package com.busycoder.ajaxemail.config;

import com.busycoder.ajaxemail.model.User;
import com.busycoder.ajaxemail.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSampleUsers(UserRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new User("Aarav Sharma", "aarav.sharma@example.com", "Delhi"));
                repository.save(new User("Priya Verma", "priya.verma@example.com", "Mumbai"));
                repository.save(new User("Rohan Iyer", "rohan.iyer@example.com", "Bengaluru"));
                repository.save(new User("Ananya Reddy", "ananya.reddy@example.com", "Hyderabad"));
                repository.save(new User("Kabir Singh", "kabir.singh@example.com", "Jaipur"));
            }
        };
    }
}
