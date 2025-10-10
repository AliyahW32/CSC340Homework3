package com.csc340.animalemporium;

import org.springframework.data.jpa.repository.JpaRepository;



import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByType(String type);
    List<Animal> findByNameContainingIgnoreCase(String name);
}
