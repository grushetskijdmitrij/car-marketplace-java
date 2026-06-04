package com.carplatform.controller;

import com.carplatform.model.Car;
import com.carplatform.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final CarService carService;

    public HomeController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Car> cars = carService.findAllActiveCars();
        model.addAttribute("cars", cars);
        return "index";
    }

    @GetMapping("/cars")
    public String listCars(@RequestParam(required = false) String brand,
                           @RequestParam(required = false) Double minPrice,
                           @RequestParam(required = false) Double maxPrice,
                           @RequestParam(required = false) Integer productionYear,
                           Model model) {

        List<Car> cars;
        if (brand != null || minPrice != null || maxPrice != null || productionYear != null) {
            cars = carService.searchCars(brand, minPrice, maxPrice, productionYear);
        } else {
            cars = carService.findAllActiveCars();
        }

        model.addAttribute("cars", cars);
        model.addAttribute("brand", brand);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("productionYear", productionYear);

        return "car-list";
    }
}