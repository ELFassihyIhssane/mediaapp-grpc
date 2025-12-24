package org.example.mediaclient.controller;

import org.example.mediaclient.dto.VideoDto;
import org.example.mediaclient.service.VideoServiceClient;
import org.springframework.web.bind.annotation.*;
import org.xproce.lab.Creator;
import org.xproce.lab.UploadVideoRequest;

@RestController
@RequestMapping("/api")
public class VideoController {

    private final VideoServiceClient videoService;

    public VideoController(VideoServiceClient videoService) {
        this.videoService = videoService;
    }

    // POST /api/addVideo avec body JSON
    @PostMapping("/addVideo")
    public VideoDto uploadVideo(@RequestBody VideoDto body) {

        Creator creator = Creator.newBuilder()
                .setId(body.getCreatorId())
                .setName(body.getCreatorName())
                .setEmail(body.getCreatorEmail())
                .build();

        UploadVideoRequest req = UploadVideoRequest.newBuilder()
                .setTitle(body.getTitle())
                .setDescription(body.getDescription())
                .setUrl(body.getUrl())
                .setDurationSeconds(body.getDurationSeconds())
                .setCreator(creator)
                .build();


        return videoService.uploadVideo(req);
    }

    // GET /api/video/{id}
    @GetMapping("/video/{id}")
    public VideoDto getVideo(@PathVariable String id) {
        return videoService.getVideo(id);
    }
}
