package com.aigerim.sis4.Mapping;

import com.aigerim.sis4.dto.request.DtoRequest;
import com.aigerim.sis4.dto.response.DtoResponse;
import com.aigerim.sis4.entity.EventEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventMapper {

    EventEntity toEntity(DtoRequest dto);

    DtoResponse toResponseDTO(EventEntity event);
}

