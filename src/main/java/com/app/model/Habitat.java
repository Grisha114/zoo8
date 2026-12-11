package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
public class Habitat {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Название среды обитания не может быть пустым")
    private String habitatName;
    @OneToMany(mappedBy = "habitat")
    private List<Animal> animals;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getHabitatName() { return habitatName; }
    public void setHabitatName(String n) { this.habitatName = n; }
    public List<Animal> getAnimals() { return animals; }
    public void setAnimals(List<Animal> a) { this.animals = a; }
}
