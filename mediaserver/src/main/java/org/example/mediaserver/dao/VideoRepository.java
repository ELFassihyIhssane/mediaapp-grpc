package org.example.mediaserver.dao;

import org.example.mediaserver.dao.entity.VideoEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class VideoRepository {
    private final Map<String, VideoEntity> videos = new ConcurrentHashMap<>();

    public VideoEntity save(VideoEntity video) {
        videos.put(video.getId(), video);
        return video;
    }

    public Optional<VideoEntity> findById(String id) {
        return Optional.ofNullable(videos.get(id));
    }

    public List<VideoEntity> findByCreatorId(String creatorId) {
        return videos.values().stream()
                .filter(v -> v.getCreator() != null && creatorId.equals(v.getCreator().getId()))
                .collect(Collectors.toList());
    }
}
