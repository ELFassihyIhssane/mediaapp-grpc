package org.example.mediaserver.service;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.mediaserver.dao.CreatorRepository;
import org.example.mediaserver.dao.VideoRepository;
import org.example.mediaserver.dao.entity.CreatorEntity;
import org.example.mediaserver.dao.entity.VideoEntity;
import org.example.mediaserver.mapper.CreatorMapper;
import org.example.mediaserver.mapper.VideoMapper;
import org.xproce.lab.*;

import java.util.UUID;

@GrpcService
public class VideoGrpcService extends VideoServiceGrpc.VideoServiceImplBase {

    private final VideoRepository videoRepo;
    private final CreatorRepository creatorRepo;
    private final VideoMapper videoMapper;
    private final CreatorMapper creatorMapper;

    public VideoGrpcService(VideoRepository videoRepo,
                            CreatorRepository creatorRepo,
                            VideoMapper videoMapper,
                            CreatorMapper creatorMapper) {
        this.videoRepo = videoRepo;
        this.creatorRepo = creatorRepo;
        this.videoMapper = videoMapper;
        this.creatorMapper = creatorMapper;
    }

    @Override
    public void uploadVideo(UploadVideoRequest request, StreamObserver<Video> responseObserver) {
        try {
            // 1) générer id vidéo
            String videoId = UUID.randomUUID().toString();

            // 2) sauvegarder creator (si pas déjà)
            CreatorEntity creator = creatorMapper.fromProto(request.getCreator());
            creatorRepo.save(creator);

            // 3) mapper request -> entity et save
            VideoEntity entity = videoMapper.fromUploadRequest(videoId, request);
            videoRepo.save(entity);

            // 4) entity -> proto et répondre
            Video video = videoMapper.toProto(entity);
            responseObserver.onNext(video);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void getVideo(VideoIdRequest request, StreamObserver<Video> responseObserver) {
        videoRepo.findById(request.getId())
                .map(videoMapper::toProto)
                .ifPresentOrElse(v -> {
                    responseObserver.onNext(v);
                    responseObserver.onCompleted();
                }, () -> responseObserver.onError(
                        Status.NOT_FOUND.withDescription("Video not found: " + request.getId()).asRuntimeException()
                ));
    }
}
