package org.example.mediaclient.controller;

import org.example.mediaclient.dto.CreatorDto;
import org.example.mediaclient.dto.VideoStreamDto;
import org.example.mediaclient.service.CreatorServiceClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CreatorController {

    private final CreatorServiceClient creatorService;

    public CreatorController(CreatorServiceClient creatorService) {
        this.creatorService = creatorService;
    }

    @GetMapping("/creator/{id}")
    public CreatorDto getCreator(@PathVariable String id) {
        return creatorService.getCreator(id);
    }

    @GetMapping("/creator/{id}/videos")
    public VideoStreamDto getCreatorVideos(@PathVariable String id) {
        return creatorService.getCreatorVideos(id);
    }
}
