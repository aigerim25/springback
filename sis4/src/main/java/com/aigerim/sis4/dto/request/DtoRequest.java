package com.aigerim.sis4.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Getter
@Setter
public class DtoRequest {

    @NotNull
    private String name;

    @Email
    private String organizerContact;

    @Min(value = 0)
    private BigDecimal ticketPrices;

    private Timestamp eventDate;

    private String eventDescription;
}