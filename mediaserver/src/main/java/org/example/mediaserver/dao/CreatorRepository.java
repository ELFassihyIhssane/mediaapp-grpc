package org.example.mediaserver.dao;

import org.example.mediaserver.dao.entity.CreatorEntity;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CreatorRepository {
    private final Map<String, CreatorEntity> creators = new ConcurrentHashMap<>();

    public CreatorEntity save(CreatorEntity creator) {
        creators.put(creator.getId(), creator);
        return creator;
    }

    public Optional<CreatorEntity> findById(String id) {
        return Optional.ofNullable(creators.get(id));
    }
}
