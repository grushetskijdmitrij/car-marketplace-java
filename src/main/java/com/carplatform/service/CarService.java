package com.carplatform.service;

import com.carplatform.model.Car;
import com.carplatform.model.User;
import com.carplatform.repository.CarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Transactional(readOnly = true)
    public List<Car> findAllActiveCars() {
        return carRepository.findBySoldFalse();
    }

    @Transactional(readOnly = true)
    public List<Car> findCarsByOwner(User owner) {
        return carRepository.findByOwner(owner);
    }

    @Transactional(readOnly = true)
    public List<Car> findAll() {
        return carRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Car findById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Автомобиль не найден"));
    }

    @Transactional
    public Car saveCar(Car car) {
        return carRepository.save(car);
    }

    @Transactional
    public Car updateCar(Long id, Car updatedCar, User currentUser) {
        Car existingCar = findById(id);

        boolean isAdmin = currentUser.getRole().name().equals("ROLE_ADMIN");
        boolean isOwner = existingCar.getOwner().getId().equals(currentUser.getId());

        if (!isOwner && !isAdmin) {
            throw new SecurityException("Вы не являетесь владельцем этого объявления");
        }

        existingCar.setBrand(updatedCar.getBrand());
        existingCar.setModel(updatedCar.getModel());
        existingCar.setProductionYear(updatedCar.getProductionYear());
        existingCar.setPrice(updatedCar.getPrice());
        existingCar.setDescription(updatedCar.getDescription());
        existingCar.setImageUrl(updatedCar.getImageUrl());

        return carRepository.save(existingCar);
    }

    @Transactional
    public void deleteCar(Long id, User currentUser) {
        Car car = findById(id);

        boolean isAdmin = currentUser.getRole().name().equals("ROLE_ADMIN");
        boolean isOwner = car.getOwner().getId().equals(currentUser.getId());

        if (!isOwner && !isAdmin) {
            throw new SecurityException("Вы не являетесь владельцем этого объявления");
        }

        carRepository.delete(car);
    }

    @Transactional
    public void deleteById(Long id) {
        carRepository.deleteById(id);
    }

    @Transactional
    public Car markAsSold(Long id, User currentUser) {
        Car car = findById(id);

        boolean isAdmin = currentUser.getRole().name().equals("ROLE_ADMIN");
        boolean isOwner = car.getOwner().getId().equals(currentUser.getId());

        if (!isOwner && !isAdmin) {
            throw new SecurityException("Вы не являетесь владельцем этого объявления");
        }

        car.setSold(true);
        return carRepository.save(car);
    }

    @Transactional(readOnly = true)
    public List<Car> searchCars(String brand, Double minPrice, Double maxPrice, Integer productionYear) {
        return carRepository.searchCars(brand, minPrice, maxPrice, productionYear);
    }
}