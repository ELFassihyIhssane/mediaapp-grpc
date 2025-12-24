package org.example.mediaserver.service;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.mediaserver.dao.CreatorRepository;
import org.example.mediaserver.dao.VideoRepository;
import org.example.mediaserver.mapper.CreatorMapper;
import org.example.mediaserver.mapper.VideoMapper;
import org.xproce.lab.*;

import java.util.stream.Collectors;

@GrpcService
public class CreatorGrpcService extends CreatorServiceGrpc.CreatorServiceImplBase {

    private final CreatorRepository creatorRepo;
    private final VideoRepository videoRepo;
    private final CreatorMapper creatorMapper;
    private final VideoMapper videoMapper;

    public CreatorGrpcService(CreatorRepository creatorRepo,
                              VideoRepository videoRepo,
                              CreatorMapper creatorMapper,
                              VideoMapper videoMapper) {
        this.creatorRepo = creatorRepo;
        this.videoRepo = videoRepo;
        this.creatorMapper = creatorMapper;
        this.videoMapper = videoMapper;
    }

    @Override
    public void getCreator(CreatorIdRequest request, StreamObserver<Creator> responseObserver) {
        creatorRepo.findById(request.getId())
                .map(creatorMapper::toProto)
                .ifPresentOrElse(c -> {
                    responseObserver.onNext(c);
                    responseObserver.onCompleted();
                }, () -> responseObserver.onError(
                        Status.NOT_FOUND.withDescription("Creator not found: " + request.getId()).asRuntimeException()
                ));
    }

    @Override
    public void getCreatorVideos(CreatorIdRequest request, StreamObserver<VideoStream> responseObserver) {
        // vérifier que le creator existe
        if (creatorRepo.findById(request.getId()).isEmpty()) {
            responseObserver.onError(Status.NOT_FOUND.withDescription("Creator not found: " + request.getId()).asRuntimeException());
            return;
        }

        java.util.List<Video> videos = videoRepo.findByCreatorId(request.getId())
                .stream()
                .map(videoMapper::toProto)
                .collect(Collectors.toList());


        VideoStream stream = VideoStream.newBuilder().addAllVideos(videos).build();
        responseObserver.onNext(stream);
        responseObserver.onCompleted();
    }
}
