package com.ll.wiseSaying.service;

import com.ll.global.AppContext;
import com.ll.wiseSaying.entity.WiseSaying;
import com.ll.wiseSaying.repository.WiseRepository;

import java.util.List;

public class WiseService {

    WiseRepository repository = AppContext.wiseRepository;

    public WiseSaying write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying(0, content, author);
        return repository.save(wiseSaying);
    }

    public void init() {
        repository.init();
    }

    public List<WiseSaying> findAll() {
        return repository.findAll();
    }

    public WiseSaying findById(int id) {
        return repository.findById(id);
    }

    public void update(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.setContent(content);
        wiseSaying.setAuthor(author);
        repository.save(wiseSaying);
//        repository.update(id, content, author);
    }

    public void delete(int id) {
        repository.delete(id);
    }

    public void build() {
        repository.build();
    }
}
