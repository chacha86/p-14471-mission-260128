package org.example.domain.wiseSaying.repository;

import org.example.domain.wiseSaying.entity.WiseSaying;

import java.util.ArrayList;
import java.util.List;

public class WiseSayingRepository {
    private int id = 1;
    private List<WiseSaying> list = new ArrayList<>();

    public WiseSaying save(String content, String author) {
        WiseSaying newWiseSaying = new WiseSaying(id++, content, author);
        list.add(newWiseSaying);

        return newWiseSaying;
    }

    public List<WiseSaying> showList() {
        return list;
    }

    public boolean deleteWiseSaying(int deleteId) {
        // deleteId번 명언 찾기
        for (int i = 0; i < list.size(); i++) {
            WiseSaying ws = list.get(i);
            if (ws.getId() == deleteId) {
                list.remove(i);
                return true;
            }

        }
        return false;
    }

    public void modifyAndSaveWiseSaying(int modifyId, String content, String author) {
        // modifyId번 명언 찾기
        for (int i = 0; i < list.size(); i++) {
            WiseSaying ws = list.get(i);
            // 수정
            if (ws.getId() == modifyId) {
                ws.setContent(content);
                ws.setAuthor(author);
            }
        }
    }

    public WiseSaying findWiseSaying(int id) {
        for (WiseSaying ws : list) {
            if (ws.getId() == id) {
                return ws;
            }
        }
        // 없으면
        return null;
    }
}
