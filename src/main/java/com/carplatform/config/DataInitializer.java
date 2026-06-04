package com.carplatform.config;

import com.carplatform.model.Car;
import com.carplatform.model.Role;
import com.carplatform.model.User;
import com.carplatform.repository.CarRepository;
import com.carplatform.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepo, CarRepository carRepo, PasswordEncoder encoder) {
        return args -> {

            if (userRepo.count() > 0) {
                System.out.println("База уже содержит данные, пропускаем инициализацию");
                return;
            }


            System.out.println("Инициализация завершена: " + userRepo.count() + " пользователей, " + carRepo.count() + " автомобилей");
        };
    }
}