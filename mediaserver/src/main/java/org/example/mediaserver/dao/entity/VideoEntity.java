package org.example.mediaserver.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class VideoEntity {
    private String id;
    private String title;
    private String description;
    private String url;
    private int durationSeconds;
    private CreatorEntity creator;
}
