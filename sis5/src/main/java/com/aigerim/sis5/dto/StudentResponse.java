package com.aigerim.sis5.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@Schema
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    @Schema(example="1")
    private Long id;

    @Schema(example="Business School")
    private String major;

    @Schema(example="Bolat")
    private String name;

    @Schema(example="84")
    private double overall_grade;

    @Schema(example="2")
    private int year;
}
