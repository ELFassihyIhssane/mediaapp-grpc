package org.example.mediaserver.mapper;

import org.example.mediaserver.dao.entity.VideoEntity;
import org.springframework.stereotype.Component;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;

@Component
public class VideoMapper {

    private final CreatorMapper creatorMapper;

    public VideoMapper(CreatorMapper creatorMapper) {
        this.creatorMapper = creatorMapper;
    }

    public VideoEntity fromUploadRequest(String id, UploadVideoRequest req) {
        return new VideoEntity(
                id,
                req.getTitle(),
                req.getDescription(),
                req.getUrl(),
                req.getDurationSeconds(), // <-- duration_seconds -> durationSeconds en Java
                creatorMapper.fromProto(req.getCreator())
        );
    }

    public Video toProto(VideoEntity e) {
        return Video.newBuilder()
                .setId(e.getId())
                .setTitle(e.getTitle())
                .setDescription(e.getDescription())
                .setUrl(e.getUrl())
                .setDurationSeconds(e.getDurationSeconds())
                .setCreator(creatorMapper.toProto(e.getCreator()))
                .build();
    }
}
