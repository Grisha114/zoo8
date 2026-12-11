package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
public class Aviary {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Укажите статус благоустройства")
    private String improvement;
    @NotNull @DecimalMin("0.1")
    private Double aviaryLength;
    @NotNull @DecimalMin("0.1")
    private Double aviaryWidth;
    @NotNull @DecimalMin("0.1")
    private Double aviaryArea;
    @OneToMany(mappedBy = "aviary")
    private List<Animal> animals;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getImprovement() { return improvement; }
    public void setImprovement(String i) { this.improvement = i; }
    public Double getAviaryLength() { return aviaryLength; }
    public void setAviaryLength(Double l) { this.aviaryLength = l; }
    public Double getAviaryWidth() { return aviaryWidth; }
    public void setAviaryWidth(Double w) { this.aviaryWidth = w; }
    public Double getAviaryArea() { return aviaryArea; }
    public void setAviaryArea(Double a) { this.aviaryArea = a; }
    public List<Animal> getAnimals() { return animals; }
    public void setAnimals(List<Animal> a) { this.animals = a; }
}
