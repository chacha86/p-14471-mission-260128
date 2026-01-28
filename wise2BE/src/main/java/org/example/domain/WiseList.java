package org.example.domain;

import java.util.ArrayList;
import java.util.List;

public class WiseList {
    private final List<Wise> lists;
    private Long lastId;

    // init
    public WiseList() {
        this.lists = new ArrayList<>();
        this.lastId = 1L;
    }

    // 명언 추가 - id update (unique)
    public Wise addWise(String content, String author) {
        lastId++;
        Wise wise = new Wise(lastId, author, content);
        lists.add(wise);
        return wise;
    }

    // 명언 목록 반환
    public List<Wise> getWiseList() {
        return lists;
    }

    public Long getLastId() {
        return lastId;
    }

    // ID로 해당 명언 찾기
    public Wise findWiseById(Long id) {
        for (Wise wise : lists) {
            if (wise.getId().equals(id)) {
                return wise;
            }
        }
        return null; // ID에 해당하는 명언이 없을 경우
    }

    // 명언 삭제
    public boolean deleteWise(Long id) {
        Wise wiseToDelete = findWiseById(id);
        if (wiseToDelete != null) {
            lists.remove(wiseToDelete);
            return true;
        }
        return false; // 삭제할 명언이 없을 경우
    }

    // 명언 수정
    // 기존 명언 객체를 찾아서 내용을 업데이트
    public void modifyWise(Long id, String newContent, String newAuthor) {
        Wise wiseToModify = findWiseById(id);
        System.out.println("명언(기존): " + wiseToModify.getContent());
        wiseToModify.setContent(newContent);
        wiseToModify.setAuthor(newAuthor);
    }

    // 마지막 id 가졍기
    public Long getCurrentLastId() {
        return lastId;
    }
}
