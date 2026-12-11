package com.app.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

// Сущность "Совместительство" — связывает сотрудника с дополнительной должностью.
// Связь с Worker — один-к-одному: у каждого сотрудника не более одной записи совмещения.
// Связь с Position — много-к-одному: одну должность могут совмещать разные сотрудники.
@Entity
public class Combination {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "worker_id", unique = true)
    @NotNull(message = "Выберите сотрудника")
    private Worker worker;

    @ManyToOne
    @JoinColumn(name = "position_id")
    @NotNull(message = "Выберите должность")
    private Position position;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Worker getWorker() { return worker; }
    public void setWorker(Worker w) { this.worker = w; }
    public Position getPosition() { return position; }
    public void setPosition(Position p) { this.position = p; }
}
