package com.carplatform.controller;

import com.carplatform.model.Car;
import com.carplatform.model.User;
import com.carplatform.service.CarService;
import com.carplatform.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


@Controller
public class UserController {

    private final UserService userService;
    private final CarService carService;

    public UserController(UserService userService, CarService carService) {
        this.userService = userService;
        this.carService = carService;
    }


    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        model.addAttribute("user", user);
        return "user-profile";
    }


    @GetMapping("/my-cars")
    public String myCars(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        List<Car> cars = carService.findCarsByOwner(user);
        model.addAttribute("cars", cars);
        model.addAttribute("user", user);
        return "my-cars";
    }
}