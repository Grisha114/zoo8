package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
public class UserRole {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Название роли не может быть пустым")
    private String userRoleName;
    @OneToMany(mappedBy = "userRole")
    private List<Worker> workers;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUserRoleName() { return userRoleName; }
    public void setUserRoleName(String n) { this.userRoleName = n; }
    public List<Worker> getWorkers() { return workers; }
    public void setWorkers(List<Worker> w) { this.workers = w; }
}
