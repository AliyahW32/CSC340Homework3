package com.csc340.animalemporium;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/animals")
public class AnimalController {

    private final AnimalService service;

    public AnimalController(AnimalService service) {
        this.service = service;
    }

    @GetMapping
    public String getAllAnimals(Model model) {
        List<Animal> animals = service.getAllAnimals();
        model.addAttribute("animalList", animals);
        model.addAttribute("pageTitle", "All Animals");
        return "animal-list";
    }

    @GetMapping("/{id}")
    public String getAnimalById(@PathVariable Long id, Model model) {
        Animal animal = service.getAnimalById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found"));
        model.addAttribute("animal", animal);
        return "animal-details";
    }

    @GetMapping("/category/{species}")
    public String getAnimalsBySpecies(@PathVariable String species, Model model) {
        List<Animal> animals = service.getAnimalsByType(species);
        model.addAttribute("animalList", animals);
        model.addAttribute("pageTitle", "Animals of type: " + species);
        model.addAttribute("selectedType", species);
        return "animal-list";
    }

    @GetMapping("/search")
    public String searchByName(@RequestParam(name = "name", required = false) String name, Model model) {
        if (name == null || name.isBlank()) {
            return "redirect:/animals";
        }
        List<Animal> animals = service.searchByName(name);
        model.addAttribute("animalList", animals);
        model.addAttribute("pageTitle", "Search results for: " + name);
        model.addAttribute("searchTerm", name);
        return "animal-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("animal", new Animal());
        model.addAttribute("pageTitle", "Add New Animal");
        return "animal-create";
    }

    @PostMapping("/new")
    public String addAnimal(@ModelAttribute Animal animal) {
        Animal saved = service.addAnimal(animal);
        return "redirect:/animals/" + saved.getAnimalId();
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Animal animal = service.getAnimalById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found"));
        model.addAttribute("animal", animal);
        model.addAttribute("pageTitle", "Update Animal");
        return "animal-update";
    }

    @PostMapping("/update/{id}")
    public String updateAnimal(@PathVariable Long id, @ModelAttribute Animal updatedAnimal) {
        Animal saved = service.updateAnimal(id, updatedAnimal);
        return "redirect:/animals/" + saved.getAnimalId();
    }

    @GetMapping("/delete/{id}")
    public String deleteAnimal(@PathVariable Long id) {
        service.deleteAnimal(id);
        return "redirect:/animals";
    }

    @GetMapping("/")
    public String redirectToList() {
        return "redirect:/animals";
    }
}
