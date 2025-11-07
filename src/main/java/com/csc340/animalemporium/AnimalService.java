package com.csc340.animalemporium;

import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class AnimalService {

    private final AnimalRepository repository;

    public AnimalService(AnimalRepository repository) {
        this.repository = repository;
    }

    public List<Animal> getAllAnimals() {
        return repository.findAll();
    }

    public Optional<Animal> getAnimalById(Long id) {
        return repository.findById(id);
    }

    public Animal addAnimal(Animal animal) {
        return repository.save(animal);
    }

    public Animal updateAnimal(Long id, Animal updatedAnimal) {
        return repository.findById(id)
                .map(animal -> {
                    animal.setName(updatedAnimal.getName());
                    animal.setDescription(updatedAnimal.getDescription());
                    animal.setType(updatedAnimal.getType());
                    animal.setAge(updatedAnimal.getAge());
                    animal.setImageUrl(updatedAnimal.getImageUrl());
                    animal.setAddedDate(updatedAnimal.getAddedDate());
                    return repository.save(animal);
                })
                .orElseThrow(() -> new RuntimeException("Animal not found"));
    }

    public void deleteAnimal(Long id) {
        repository.deleteById(id);
    }

    public List<Animal> getAnimalsByType(String type) {
        return repository.findByType(type);
    }

    public List<Animal> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}
