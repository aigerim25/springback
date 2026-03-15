package com.aigerim.sis4.Service;

import com.aigerim.sis4.Mapping.EventMapper;
import com.aigerim.sis4.Repository.EventRepository;
import com.aigerim.sis4.dto.request.DtoRequest;
import com.aigerim.sis4.dto.response.DtoResponse;
import com.aigerim.sis4.entity.EventEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    public DtoResponse createEvent(DtoRequest dtoRequest) {
        log.info("Creating event with name: {}", dtoRequest.getName());

        EventEntity eventEntity = eventMapper.toEntity(dtoRequest);
        EventEntity savedEvent = eventRepository.save(eventEntity);

        log.info("Event created successfully with id: {}", savedEvent.getId());

        return eventMapper.toResponseDTO(savedEvent);
    }

    public List<DtoResponse> getAllEvents() {
        log.info("Fetching all events");

        return eventRepository.findAll()
                .stream()
                .map(eventMapper::toResponseDTO)
                .toList();
    }
}
