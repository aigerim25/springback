package com.aigerim.sis4.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Getter
@Setter
public class DtoResponse {

    private Integer id;
    private String name;
    private Timestamp eventDate;
    private String eventDescription;
    private String organizerContact;
    private BigDecimal ticketPrices;
}
