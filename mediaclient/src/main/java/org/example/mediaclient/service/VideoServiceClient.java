package org.example.mediaclient.service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.example.mediaclient.dto.VideoDto;
import org.example.mediaclient.mapper.VideoMapper;
import org.springframework.stereotype.Service;
import org.xproce.lab.*;

@Service
public class VideoServiceClient {

    @GrpcClient("mediaserver")
    private VideoServiceGrpc.VideoServiceBlockingStub stub;

    private final VideoMapper mapper;

    public VideoServiceClient(VideoMapper mapper) {
        this.mapper = mapper;
    }

    public VideoDto uploadVideo(UploadVideoRequest req) {
        Video v = stub.uploadVideo(req);
        return mapper.fromProto(v);
    }

    public VideoDto getVideo(String id) {
        Video v = stub.getVideo(VideoIdRequest.newBuilder().setId(id).build());
        return mapper.fromProto(v);
    }
}
