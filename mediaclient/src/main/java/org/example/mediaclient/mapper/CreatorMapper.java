package org.example.mediaclient.mapper;

import org.example.mediaclient.dto.CreatorDto;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {
    public CreatorDto fromProto(Creator c) {
        CreatorDto dto = new CreatorDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setEmail(c.getEmail());
        return dto;
    }
}
