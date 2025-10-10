package com.csc340.animalemporium;

import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/animals")
public class AnimalController {

    private final AnimalService service;

    public AnimalController(AnimalService service) {
        this.service = service;
    }

    @GetMapping
    public List<Animal> getAllAnimals() {
        return service.getAllAnimals();
    }

    @GetMapping("/{id}")
    public Animal getAnimalById(@PathVariable Long id) {
        return service.getAnimalById(id).orElseThrow(() -> new RuntimeException("Animal not found"));
    }

    @PostMapping
    public Animal addAnimal(@RequestBody Animal animal) {
        return service.addAnimal(animal);
    }

    @PutMapping("/{id}")
    public Animal updateAnimal(@PathVariable Long id, @RequestBody Animal updatedAnimal) {
        return service.updateAnimal(id, updatedAnimal);
    }

    @DeleteMapping("/{id}")
    public void deleteAnimal(@PathVariable Long id) {
        service.deleteAnimal(id);
    }

    @GetMapping("/category/{species}")
    public List<Animal> getAnimalsBySpecies(@PathVariable String species) {
        return service.getAnimalsByType(species);
    }

    @GetMapping("/search")
    public List<Animal> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }
}
