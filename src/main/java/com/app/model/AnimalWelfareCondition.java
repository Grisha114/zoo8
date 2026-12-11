package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
public class AnimalWelfareCondition {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Укажите качество условий")
    private String qualityCondition;
    @NotBlank(message = "Укажите тип питания")
    private String diet;
    @NotBlank(message = "Укажите дату осмотра")
    private String medicalCheckup;
    @OneToMany(mappedBy = "welfareCondition")
    private List<Animal> animals;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getQualityCondition() { return qualityCondition; }
    public void setQualityCondition(String q) { this.qualityCondition = q; }
    public String getDiet() { return diet; }
    public void setDiet(String d) { this.diet = d; }
    public String getMedicalCheckup() { return medicalCheckup; }
    public void setMedicalCheckup(String m) { this.medicalCheckup = m; }
    public List<Animal> getAnimals() { return animals; }
    public void setAnimals(List<Animal> a) { this.animals = a; }
}
