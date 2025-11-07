package com.csc340.animalemporium;

import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long animalId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    // extra attributes
    private String type; // e.g. "Cow", "Pig", "Chicken"
    private int age;
    @Column(length = 1024)
    private String imageUrl;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date addedDate;


    public Animal() {}

    public Animal(String name, String description, String type, int age, Date addedDate) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.age = age;
        this.addedDate = addedDate;
    }

    public Animal(String name, String description, String type, int age, Date addedDate, String imageUrl) {
        this(name, description, type, age, addedDate);
        this.imageUrl = imageUrl;
    }

    // getters and setters
    public Long getAnimalId() {
        return animalId;
    }

    public void setAnimalId(Long animalId) {
        this.animalId = animalId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
