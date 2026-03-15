package com.aigerim.sis4.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "events")
@Getter
@Setter
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "event_date")
    private Timestamp eventDate;

    @Column(name = "event_description", length = 100)
    private String eventDescription;

    @Column(name = "organizer_contact", unique = true, length = 255)
    private String organizerContact;

    @Column(name = "ticket_prices")
    private BigDecimal ticketPrices;

    public EventEntity() {
    }
}