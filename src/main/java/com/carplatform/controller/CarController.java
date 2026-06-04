package com.carplatform.controller;

import com.carplatform.model.Car;
import com.carplatform.model.User;
import com.carplatform.service.CarService;
import com.carplatform.service.FileStorageService;
import com.carplatform.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;
    private final UserService userService;
    private final FileStorageService fileStorageService;

    public CarController(CarService carService, UserService userService, FileStorageService fileStorageService) {
        this.carService = carService;
        this.userService = userService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("car", new Car());
        model.addAttribute("isEdit", false);
        return "car-form";
    }

    @PostMapping("/new")
    public String createCar(@ModelAttribute Car car, Authentication authentication) {
        User owner = userService.findByUsername(authentication.getName());
        car.setOwner(owner);

        if (car.getImageFile() != null && !car.getImageFile().isEmpty()) {
            String imageUrl = fileStorageService.storeFile(car.getImageFile());
            car.setImageUrl(imageUrl);
        }

        carService.saveCar(car);
        return "redirect:/my-cars";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, Authentication authentication) {
        Car car = carService.findById(id);
        User currentUser = userService.findByUsername(authentication.getName());

        boolean isAdmin = currentUser.getRole().name().equals("ROLE_ADMIN");
        boolean isOwner = car.getOwner().getId().equals(currentUser.getId());

        if (!isOwner && !isAdmin) {
            return "redirect:/";
        }

        model.addAttribute("car", car);
        model.addAttribute("isEdit", true);
        return "car-form";
    }

    @PostMapping("/edit/{id}")
    public String updateCar(@PathVariable Long id,
                            @ModelAttribute Car car,
                            Authentication authentication) {
        User currentUser = userService.findByUsername(authentication.getName());

        if (car.getImageFile() != null && !car.getImageFile().isEmpty()) {
            String imageUrl = fileStorageService.storeFile(car.getImageFile());
            car.setImageUrl(imageUrl);
        }

        carService.updateCar(id, car, currentUser);
        return "redirect:/my-cars";
    }

    @PostMapping("/delete/{id}")
    public String deleteCar(@PathVariable Long id, Authentication authentication) {
        User currentUser = userService.findByUsername(authentication.getName());
        carService.deleteCar(id, currentUser);
        return "redirect:/my-cars";
    }

    @PostMapping("/sold/{id}")
    public String markAsSold(@PathVariable Long id, Authentication authentication) {
        User currentUser = userService.findByUsername(authentication.getName());
        carService.markAsSold(id, currentUser);
        return "redirect:/my-cars";
    }
}