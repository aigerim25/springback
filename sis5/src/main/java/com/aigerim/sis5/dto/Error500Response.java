package com.aigerim.sis5.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema
public class Error500Response {
    @Schema(example = "500")
    private int status;

    @Schema(example = "You have a problem with server")
    private String message;

}
