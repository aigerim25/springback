package com.aigerim.sis5.Entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.persistence.*;
import lombok.*;

@Hidden
@Entity
@Table(name = "students")
@Getter
@Setter
@JacksonXmlRootElement(localName = "student")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String major;
    private String name;
    private double overall_grade;
    private int year;
}
