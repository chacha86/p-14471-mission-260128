package org.example.domain.wiseSaying.repository;

import org.example.domain.wiseSaying.entity.WiseSaying;
import org.example.standard.util.Util;

import java.util.ArrayList;
import java.util.List;

public class WiseSayingRepository {
    private int id = 1;
    private List<WiseSaying> list = new ArrayList<>();

    private final String DIR_PATH = "db/WiseSaying";
    private final String LAST_ID_PATH = DIR_PATH + "/lastId.txt";

    // 생성자
    public WiseSayingRepository() {
        loadJsonData(); // 파일에 있던 명언들 로드
        loadLastId(); // 파일에 있던 마지막 id 로드
    }

    public WiseSaying save(String content, String author) {
        WiseSaying newWiseSaying = new WiseSaying(id, content, author);
        list.add(newWiseSaying);

        // 디렉토리 생성
        Util.file.mkdir(DIR_PATH);

        // json 파일 생성 및 갱신
        String json = Util.wiseSayingToJson.toJson(newWiseSaying);
        String jsonPath = DIR_PATH + "/" + id + ".json";
        Util.file.set(jsonPath, json);

        // lastId 갱신
        Util.file.set(LAST_ID_PATH, String.valueOf(id));

        id++;

        return newWiseSaying;
    }

    public List<WiseSaying> showList() {
        return list;
    }

    // json -> 메모리 로딩
    // data.json 파일 제외한 json 파일을 로딩해야 함.
    public void loadJsonData() {
        list.clear();

        if (!Util.file.exists(DIR_PATH)) return;

        String[] fileNames = Util.file.getFileNames(DIR_PATH);

        for (String fileName : fileNames) {
            if (fileName.equals("lastId.txt")) continue;
            if (fileName.equals("data.json")) continue;

            String jsonPath = DIR_PATH + "/" + fileName;
            String json = Util.file.get(jsonPath);

            WiseSaying wiseSaying =
                    Util.wiseSayingToJson.fromJson(json);

            list.add(wiseSaying);
        }
    }

    // lastId 로딩
    private void loadLastId() {
        if (!Util.file.exists(LAST_ID_PATH)) {
            id = 1;
            return;
        }

        String lastId = Util.file.get(LAST_ID_PATH);
        id = Integer.parseInt(lastId) + 1;
    }

    // 삭제 (메모리 + 파일)
    public boolean deleteWiseSaying(int deleteId) {
        for (int i = 0; i < list.size(); i++) {
            WiseSaying ws = list.get(i);
            if (ws.getId() == deleteId) {
                list.remove(i);

                String filePath = DIR_PATH + "/" + deleteId + ".json";
                Util.file.delete(filePath);

                return true;
            }
        }
        return false;
    }

    // 수정 + 파일 덮어쓰기
    public void modifyAndSaveWiseSaying(int modifyId, String content, String author) {
        for (WiseSaying ws : list) {
            if (ws.getId() == modifyId) {
                ws.setContent(content);
                ws.setAuthor(author);

                String filePath = DIR_PATH + "/" + modifyId + ".json";
                String json = Util.wiseSayingToJson.toJson(ws);
                Util.file.set(filePath, json);

                break;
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

    private String toJsonArray(List<WiseSaying> list) {
        StringBuilder sb = new StringBuilder();

        sb.append("[\n");

        for (int i = 0; i < list.size(); i++) {
            WiseSaying ws = list.get(i);

            String json = Util.wiseSayingToJson.toJson(ws);
            sb.append(json);

            // 마지막 요소가 아니면 콤마 추가
            if (i < list.size() - 1) {
                sb.append(",\n");
            }
        }

        sb.append("]");

        return sb.toString();
    }

    public void buildDataFile() {
        List<WiseSaying> list = showList(); // 모든 명언 조회

        String json = toJsonArray(list);
//        System.out.println("data.json에 담을 json 파일 내용: " + json);
        Util.file.set("db/WiseSaying/data.json", json);
    }
}
