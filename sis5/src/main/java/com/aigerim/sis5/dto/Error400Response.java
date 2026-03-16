package com.aigerim.sis5.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema
public class Error400Response {
    @Schema(example = "404")
    private int status;

    @Schema(example = "Validation failed")
    private String message;
}

