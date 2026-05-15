package br.com.carstore.controller;

import br.com.carstore.model.CarEntity;
import br.com.carstore.repository.CarRepository;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class WebCarController {

    private final CarRepository carRepository;

    public WebCarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @GetMapping
    public String listCars(Model model) {
        model.addAttribute("cars", carRepository.findAll());
        return "index";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/cars/new")
    public String newCarForm(Model model) {
        model.addAttribute("car", new CarEntity());
        return "form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/cars")
    public String saveCar(@Valid @ModelAttribute("car") CarEntity car, BindingResult result) {
        if (result.hasErrors()) {
            return "form";
        }
        carRepository.save(car);
        return "redirect:/";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/cars/edit/{id}")
    public String editCarForm(@PathVariable Long id, Model model) {
        CarEntity car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Carro inválido: " + id));
        model.addAttribute("car", car);
        return "form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/cars/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        CarEntity car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Carro inválido: " + id));
        carRepository.delete(car);
        return "redirect:/";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
