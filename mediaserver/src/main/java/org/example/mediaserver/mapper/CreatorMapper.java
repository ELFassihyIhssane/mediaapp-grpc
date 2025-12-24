package org.example.mediaserver.mapper;

import org.example.mediaserver.dao.entity.CreatorEntity;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {

    public CreatorEntity fromProto(Creator c) {
        return new CreatorEntity(c.getId(), c.getName(), c.getEmail());
    }

    public Creator toProto(CreatorEntity e) {
        return Creator.newBuilder()
                .setId(e.getId())
                .setName(e.getName())
                .setEmail(e.getEmail())
                .build();
    }
}
