package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
public class Position {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Название должности не может быть пустым")
    private String positionName;
    @OneToMany(mappedBy = "position")
    private List<Combination> combinations;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPositionName() { return positionName; }
    public void setPositionName(String n) { this.positionName = n; }
    public List<Combination> getCombinations() { return combinations; }
    public void setCombinations(List<Combination> c) { this.combinations = c; }
}
