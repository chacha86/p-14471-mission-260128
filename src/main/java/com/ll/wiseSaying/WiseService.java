package com.ll.wiseSaying;

import java.util.List;

public class WiseService {

    WiseRepository repository = new WiseRepository();

    public int write(String content, String author) {
        return repository.save(content, author);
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

    public void update(int id, String content, String author) {
        repository.update(id, content, author);
    }

    public void delete(int id) {
        repository.delete(id);
    }

    public void build() {
        repository.build();
    }
}
