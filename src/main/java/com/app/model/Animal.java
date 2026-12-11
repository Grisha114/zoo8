package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
public class Animal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Кличка не может быть пустой")
    private String animalName;
    @NotBlank(message = "Укажите пол животного")
    private String gender;
    @NotNull @Min(0) @Max(200)
    private Integer age;
    @NotNull @DecimalMin("0.01")
    private Double weight;
    @NotNull @DecimalMin("0.01")
    private Double bodyLength;
    @NotNull @Min(1)
    private Integer uniqueNumber;

    @Size(max = 2000)
    private String description;

    @Size(max = 500)
    private String photoUrl;

    @ManyToOne @JoinColumn(name = "animal_type_id")
    @NotNull(message = "Выберите вид животного")
    private AnimalType animalType;

    @ManyToOne @JoinColumn(name = "welfare_condition_id")
    @NotNull(message = "Выберите условия содержания")
    private AnimalWelfareCondition welfareCondition;

    @ManyToOne @JoinColumn(name = "worker_id")
    @NotNull(message = "Выберите сотрудника")
    private Worker worker;

    @ManyToOne @JoinColumn(name = "aviary_id")
    @NotNull(message = "Выберите вольер")
    private Aviary aviary;

    @ManyToOne @JoinColumn(name = "habitat_id")
    @NotNull(message = "Выберите среду обитания")
    private Habitat habitat;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAnimalName() { return animalName; }
    public void setAnimalName(String n) { this.animalName = n; }
    public String getGender() { return gender; }
    public void setGender(String g) { this.gender = g; }
    public Integer getAge() { return age; }
    public void setAge(Integer a) { this.age = a; }
    public Double getWeight() { return weight; }
    public void setWeight(Double w) { this.weight = w; }
    public Double getBodyLength() { return bodyLength; }
    public void setBodyLength(Double b) { this.bodyLength = b; }
    public Integer getUniqueNumber() { return uniqueNumber; }
    public void setUniqueNumber(Integer u) { this.uniqueNumber = u; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String p) { this.photoUrl = p; }
    public AnimalType getAnimalType() { return animalType; }
    public void setAnimalType(AnimalType t) { this.animalType = t; }
    public AnimalWelfareCondition getWelfareCondition() { return welfareCondition; }
    public void setWelfareCondition(AnimalWelfareCondition w) { this.welfareCondition = w; }
    public Worker getWorker() { return worker; }
    public void setWorker(Worker w) { this.worker = w; }
    public Aviary getAviary() { return aviary; }
    public void setAviary(Aviary a) { this.aviary = a; }
    public Habitat getHabitat() { return habitat; }
    public void setHabitat(Habitat h) { this.habitat = h; }
}
