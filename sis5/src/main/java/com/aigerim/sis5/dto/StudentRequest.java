package com.aigerim.sis5.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema
public class StudentRequest {
    @Schema(example="Ainur")
    @NotBlank
    @Size(min = 2, max = 50)
    private String name;

    @Schema(example="Computer Science")
    @NotBlank
    @Size(min = 2, max = 100)
    private String major;

    @Schema(example="95.4")
    @NotBlank
    @Min(value = 0)
    private double overall_grade;

    @Schema(example="3")
    @NotBlank
    @Min(value = 1)
    @Max(value = 4)
    private int year;

}
