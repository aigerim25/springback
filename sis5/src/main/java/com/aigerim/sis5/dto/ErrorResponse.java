package com.aigerim.sis5.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema
public class ErrorResponse {
    @Schema(example = "404")
    private int status;

    @Schema(example = "Student with id 1 not found")
    private String message;
}
