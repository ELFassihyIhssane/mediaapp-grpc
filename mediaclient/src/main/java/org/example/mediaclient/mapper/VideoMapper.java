package org.example.mediaclient.mapper;

import org.example.mediaclient.dto.VideoDto;
import org.springframework.stereotype.Component;
import org.xproce.lab.Video;

@Component
public class VideoMapper {
    public VideoDto fromProto(Video v) {
        VideoDto dto = new VideoDto();
        dto.setId(v.getId());
        dto.setTitle(v.getTitle());
        dto.setDescription(v.getDescription());
        dto.setUrl(v.getUrl());
        dto.setDurationSeconds(v.getDurationSeconds());

        dto.setCreatorId(v.getCreator().getId());
        dto.setCreatorName(v.getCreator().getName());
        dto.setCreatorEmail(v.getCreator().getEmail());
        return dto;
    }
}
