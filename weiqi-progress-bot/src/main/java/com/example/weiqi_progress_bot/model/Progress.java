package com.example.weiqi_progress_bot.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "progress")
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private LocalDate date;

    @Column(name = "total_problems", nullable = false)
    private int totalProblems;

    @Column(nullable = false)
    private double accuracy;

    @Column(name = "problems_solved_today")
    private  Double problemsSolvedToday;

    @Column(name = "accuracy_solved_today")
    private Double accuracySolvedToday;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Progress() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Progress(LocalDate date, int totalProblems, double accuracy){
        this();
        this.date = date;
        this.totalProblems = totalProblems;
        this.accuracy = accuracy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getTotalProblems() {
        return totalProblems;
    }

    public void setTotalProblems(int totalProblems) {
        this.totalProblems = totalProblems;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public Double getProblemsSolvedToday() {
        return problemsSolvedToday;
    }

    public void setProblemsSolvedToday(Double problemsSolvedToday) {
        this.problemsSolvedToday = problemsSolvedToday;
    }

    public double getAccuracySolvedToday() {
        return accuracySolvedToday;
    }

    public void setAccuracySolvedToday(double accuracySolvedToday) {
        this.accuracySolvedToday = accuracySolvedToday;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void calculateDailyProgress() {
    }

    public void calculateDailyAccuracy() {

    }
}
