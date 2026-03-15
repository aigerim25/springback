package com.aigerim.sis4.Controller;

import com.aigerim.sis4.Service.EventService;
import com.aigerim.sis4.dto.request.DtoRequest;
import com.aigerim.sis4.dto.response.DtoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    public DtoResponse createEvent(@Valid @RequestBody DtoRequest dtoRequest) {
        return eventService.createEvent(dtoRequest);
    }

    @GetMapping
    public List<DtoResponse> getAllEvents() {
        return eventService.getAllEvents();
    }
}