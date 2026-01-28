package org.example.domain;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileProgram {

    /*
     * 각 명언은 개별 파일로 db/wiseSaying 폴더에 저장
     * 각 명언 파일 명 {$파일번호}.json
     * 명언 등록 시 && 수정 시 해당 파일이 갱신되어야 합니다.
     * 가장 마지막 생성 명언 번호는 db/wiseSaying/lastId.txt 파일에 숫자로 저장
     */

    private final String FILE_PATH = "db/wiseSaying";
    private final String LAST_ID_FILE = "db/wiseSaying/lastId.txt";

    // init - 만약 폴더가 없으면 생성해야 함.
    public FileProgram() {
        init();
    }

    // 1. 명언 생성 시
    public Long createWiseFile(String author, String content) {
        // 1. 파일 생성
        // 새로운 명언은 항상 상위 id 입니다.
        long lastId = getLastId();

        // 번호 증가
        long newLastId = lastId + 1;

        // 3. ㅐㄱ체 생성 및 파일 저장
        Wise wise = new Wise(newLastId, author, content);
        saveWiseSaying(wise);

        // 4. 증가된 번호 다시 lastId.txt 저장
        saveLastId(newLastId);

        return newLastId;
    }

    // 2. 명언 수정 시
    // 기존 내용을 없애고 새로운 내용으로 덮어씁니다.
    public void updateWiseFile(Long id, String author, String content) {
        Wise wise = new Wise(id, author, content);

        // 저장
        // Q 원래 파일이 있는데 충돌 or 덮어쓰기?
        // A
        saveWiseSaying(wise);
    }

    // 3. 명언 삭제 시
    // Q. 만약 lastId의 명언이 삭제된다면?
    // A. lastId는 줄이면 안됨.
    public boolean deleteWiseFile(Long id) {
        String filePath = FILE_PATH + "/" + id + ".json";
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
            return true;
        }
        return false;
    }

    // 4. 목록은 이제부터 파일에서 읽어서 보여줍니다.
    public List<Wise> findAllWises() {
        List<Wise> list = new ArrayList<>();

        long lastId = getLastId();

        for (long i = 1L; i <= lastId; i++) {
            Wise wise = findById(i);
            if (wise != null) {
                list.add(wise);
            }
        }
        return list;
    }

    public Wise findById(Long id) {
        String filePath = FILE_PATH + "/" + id + ".json";
        File file = new File(filePath);
        if (!file.exists()) {
            return null;
        }

        String json = readFile(filePath);
        return parseJsonToWise(json);
    }

    // 파일에 명언을 씁니다.
    private void saveWiseSaying(Wise wise) {
        // Path 결정
        String filePath = FILE_PATH + "/" + wise.getId() + ".json";
        writeFile(filePath, wise.toJson());
    }

    // 파일 내용을 그대로 json 파일로 저장합니다.
    public void buildWiseDataFile() {
        // 10단계 - 있는 함수를 붙여서 쓰겠습니다.
        List<Wise> wises = findAllWises();

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < wises.size(); i++) {
            Wise wise = wises.get(i);
            sb.append(wise.toJson());
            if (i < wises.size() - 1) {
                sb.append(", \n");
            }
        }

        sb.append("]");

        writeFile("db/data.json", sb.toString());

    }



    /*** 구분선 입니다. ***/
    /*** PRIVATE METHODS (CAN NOT USE IN PUBLIC) ***/

    // lastId를 갱신합니다.
    private void saveLastId(Long lastId) {
        writeFile(LAST_ID_FILE, String.valueOf(lastId));
    }

    // lastId를 가져옵니다.
    private Long getLastId() {
        try {
            File file = new File(LAST_ID_FILE);
            if(!file.exists()) {
                // 존재하지 않는다면
                return 0L;
            }
            String lastId = readFile(LAST_ID_FILE).trim();
            return Long.parseLong(lastId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void init() {
        File dir = new File(FILE_PATH);
        if (!dir.exists()) {
            dir.mkdirs(); // 폴더 생성
        }
    }

    // Utils
    // 1. 파일 쓰기
    private void writeFile(String filePath, String content) {
        // 아래 블로그 글을 읽으시면 편하게 이해할 수 있습니다.
        // 코드 작성 시 github Copilot 사용 시 아래 코드를 쉽게 짤 수 있습니다.
        // https://m.blog.naver.com/ka28/221850826909
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // 2. 파일 읽기 - 추후 필요할 수도 있나?
    private String readFile(String filePath) {
        StringBuilder sb = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return sb.toString();
    }

    private Wise parseJsonToWise (String json) {
        try {
            long id = Long.parseLong(extract(json, "\"id\": ", ","));

            // TroubleShooting -> 현재 , 까지 혹인 말고 " 까지로 수정
            String content = extract(json, "\"content\": \"", "\"");

            String author = extract(json, "\"author\": \"", "\"");

            return new Wise(id, author, content);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 조금 더 편하게 파싱하기 위해서 만들었습니다.
    private static String extract(String json, String st, String en) {
        // 무엇으로 시작 하는가
        int start = json.indexOf(st); // 예를 들어서 "id":
        if (start == -1) {
            return null;
        }

        start += st.length();

        int end = json.indexOf(en, start); // 예를 들어서 , 까지
        if (end == -1) {
            return null;
        }

        return json.substring(start, end).trim();

    }
}
