package org.example.domain;

import java.io.*;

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
    public Long createWiseFile(Long id, String author, String content) {
        // 1. 파일 생성
        // 새로운 명언은 항상 상위 id 입니다.
        Wise wise = new Wise(id, author, content);

        // 저장
        saveWiseSaying(wise);

        // 2. lastId 갱신
        saveLastId(id);

        return null;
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
    public void deleteWiseFile(Long id) {
        String filePath = FILE_PATH + "/" + id + ".json";
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }
    }

    // 파일에 명언을 씁니다.
    private void saveWiseSaying(Wise wise) {
        // Path 결정
        String filePath = FILE_PATH + "/" + wise.getId() + ".json";
        writeFile(filePath, wise.toJson());
    }

    // lastId를 갱신합니다.
    private void saveLastId(Long lastId) {
        writeFile(LAST_ID_FILE, String.valueOf(lastId));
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
}
