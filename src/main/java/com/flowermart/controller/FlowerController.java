package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.Flower;
import com.flowermart.service.FlowerService;

@Controller

public class FlowerController {
private final FlowerService flowerService;
public FlowerController(FlowerService flowerService) {
    this.flowerService = flowerService;
}

@GetMapping("/flowers")
public String showFlowers(Model model) {

    List<Flower> flowers = flowerService.getAllFlowers();

    model.addAttribute("flowers", flowers);

    return "flowers";
}

@PostMapping("/add-flower")
public String addFlower(@ModelAttribute Flower flower) {

    flowerService.saveFlower(flower);

    return "redirect:/flowers";
}
@PostMapping("/delete-flower/{id}")
public String deleteFlower(@PathVariable Integer id) {

    flowerService.deleteFlower(id);

    return "redirect:/flowers";
}
@GetMapping("/edit-flower/{id}")
public String editFlower(@PathVariable Integer id, Model model) {

    Flower flower = flowerService.getFlowerById(id)
            .orElseThrow(() -> new RuntimeException("Flower not found"));

    model.addAttribute("flower", flower);

    return "edit-flower";
}
@PostMapping("/update-flower")
public String updateFlower(@ModelAttribute Flower flower) {

    flowerService.saveFlower(flower);

    return "redirect:/flowers";
}

}
