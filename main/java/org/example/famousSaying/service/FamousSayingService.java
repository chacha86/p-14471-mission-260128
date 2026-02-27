package org.example.famousSaying.service;

import org.example.famousSaying.entity.FamousSaying;
import org.example.famousSaying.repository.FamousSayingRepository;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FamousSayingService {
    private final FamousSayingRepository famousSayingRepository = new FamousSayingRepository();
    public boolean delete(int id) {
        return famousSayingRepository.delete(id);
    }

    public Optional<FamousSaying> findById(int id) {
        return famousSayingRepository.findById(id);
    }

    public void update(FamousSaying famousSaying, String content, String author) {
        famousSaying.update(content, author);
        famousSayingRepository.save(famousSaying);
    }

    public List<FamousSaying> findAll() {
        return famousSayingRepository.findAll();
    }

    public FamousSaying create(String content, String author) {
        FamousSaying famousSaying = new FamousSaying(0, content, author);
        return famousSayingRepository.save(famousSaying);
    }

    public void createJsonBuildFile() {
        famousSayingRepository.build();
    }
}
