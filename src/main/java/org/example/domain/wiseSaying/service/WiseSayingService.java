package org.example.domain.wiseSaying.service;

import org.example.domain.wiseSaying.entity.WiseSaying;
import org.example.domain.wiseSaying.repository.WiseSayingRepository;

import java.util.List;

public class WiseSayingService {
    WiseSayingRepository wiseSayingRepository = new WiseSayingRepository();

    public WiseSaying write(String content, String author) {
        return wiseSayingRepository.save(content, author);
    }

    public List<WiseSaying> list() {
        return wiseSayingRepository.showList();
    }

    public boolean delete(int deleteId) {
        return wiseSayingRepository.deleteWiseSaying(deleteId);
    }

    public void modify(int modifyId, String newContent, String newAuthor) {
        wiseSayingRepository.modifyAndSaveWiseSaying(modifyId, newContent, newAuthor);
    }

    public WiseSaying findById(int id) {
        return wiseSayingRepository.findWiseSaying(id);
    }

    public void build() {
        wiseSayingRepository.buildDataFile();
    }
}
