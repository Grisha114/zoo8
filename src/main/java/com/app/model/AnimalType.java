package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
public class AnimalType {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Название вида не может быть пустым")
    private String animalTypeName;
    @NotNull @Min(1) @Max(200)
    private Integer maxAge;
    @NotNull @DecimalMin("0.01")
    private Double maxBodyLength;
    @NotNull @DecimalMin("0.01")
    private Double maxWeight;
    @OneToMany(mappedBy = "animalType")
    private List<Animal> animals;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAnimalTypeName() { return animalTypeName; }
    public void setAnimalTypeName(String n) { this.animalTypeName = n; }
    public Integer getMaxAge() { return maxAge; }
    public void setMaxAge(Integer a) { this.maxAge = a; }
    public Double getMaxBodyLength() { return maxBodyLength; }
    public void setMaxBodyLength(Double l) { this.maxBodyLength = l; }
    public Double getMaxWeight() { return maxWeight; }
    public void setMaxWeight(Double w) { this.maxWeight = w; }
    public List<Animal> getAnimals() { return animals; }
    public void setAnimals(List<Animal> a) { this.animals = a; }
}
