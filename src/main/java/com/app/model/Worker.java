package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
public class Worker {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Фамилия не может быть пустой")
    private String surnameWorker;
    @NotBlank(message = "Имя не может быть пустым")
    private String firstNameWorker;
    private String secondNameWorker;
    @NotBlank(message = "Логин не может быть пустым")
    private String loginWorker;
    @NotBlank(message = "Пароль не может быть пустым")
    private String passwordWorker;

    // Связь много-к-одному: много сотрудников могут иметь одну роль
    @ManyToOne
    @JoinColumn(name = "user_role_id")
    private UserRole userRole;

    // Связь один-к-одному: у одного сотрудника максимум одна запись совмещения
    @OneToOne(mappedBy = "worker", cascade = CascadeType.ALL)
    private Combination combination;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSurnameWorker() { return surnameWorker; }
    public void setSurnameWorker(String s) { this.surnameWorker = s; }
    public String getFirstNameWorker() { return firstNameWorker; }
    public void setFirstNameWorker(String f) { this.firstNameWorker = f; }
    public String getSecondNameWorker() { return secondNameWorker; }
    public void setSecondNameWorker(String s) { this.secondNameWorker = s; }
    public String getLoginWorker() { return loginWorker; }
    public void setLoginWorker(String l) { this.loginWorker = l; }
    public String getPasswordWorker() { return passwordWorker; }
    public void setPasswordWorker(String p) { this.passwordWorker = p; }
    public UserRole getUserRole() { return userRole; }
    public void setUserRole(UserRole r) { this.userRole = r; }
    public Combination getCombination() { return combination; }
    public void setCombination(Combination c) { this.combination = c; }
}
