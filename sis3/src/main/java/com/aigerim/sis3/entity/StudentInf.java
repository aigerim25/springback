package com.aigerim.sis3.entity;

import jakarta.persistence.*;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "students")
public class StudentInf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    @Column(nullable = false, unique = false)
    private int year;
    @Column(nullable = false, unique = false, length = 100)
    private String major;
    @Column(nullable = false, unique = false)
    private double overallGrade;
    public StudentInf() {}
    public StudentInf(Long id, String name, int year, String major, double overallGrade) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.major = major;
        this.overallGrade = overallGrade;
    }
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getYear() {
        return year;
    }
    public String getMajor() {
        return major;
    }
    public double getOverallGrade() {
        return overallGrade;
    }
}
