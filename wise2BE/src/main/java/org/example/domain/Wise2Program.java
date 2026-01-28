package org.example.domain;

import org.example.global.Reader;
import org.example.global.Request;

import java.util.List;

public class Wise2Program {
    private final Reader.FastReader scan;
    // private final WiseList wiseList; - 더이상 객체 참조 x
    private final FileProgram fileProgram;

    public Wise2Program(Reader.FastReader scan) {
        this.scan = scan;
        // this.wiseList = new WiseList();
        this.fileProgram = new FileProgram();
    }

    public void exit() {
        return;
    }

    // 명언 등록 - 등록 시 생성된 명언 번호 노출 & 등록 시 명언 번호 증가
    public void addWise() {
        System.out.println("명언: ");
        String content = scan.nextLine();

        System.out.println("작가: ");
        String author = scan.nextLine();

        Long id = fileProgram.createWiseFile(author, content);
        // fileProgram.createWiseFile(author, content);

        System.out.println(id + "번 명언이 등록되었습니다.");
    }

    // 목록 조회
    public void getAllWise() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("---------------------");

        List<Wise> allWise = fileProgram.findAllWises();

        // 역순으로 출력합니다.
        // TroubleShooting -> 현재 명언이 null로 나오게 됨.
        for (int i = allWise.size() - 1; i >= 0; i--) {
            Wise wise = allWise.get(i);
            System.out.println(wise.toString());
        }
    }

    // 명언 삭제 (삭제?id=1)
    public void deleteWise(Request request) {
        Long id = request.getParam("id");

        if (fileProgram.deleteWiseFile(id)) {
            System.out.println(id + "번 명언이 삭제되었습니다.");
        } else {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
        }
    }

    // 명언 수정 (수정?id=2)
    // 명언 (기존) : 과거에 집착하지 마라
    // 명언 : 현재와 자신을 사랑하라
    // 작가(기존) : 작자미상
    // 작가 : 홍길동
    public void modifyWise(Request request) {
        Long id = request.getParam("id");

        Wise modifyWise = fileProgram.findById(id);

        // Wise modifyWise = wiseList.findWiseById(id);

        if (modifyWise == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        System.out.println("명언(기존): " + modifyWise.getContent());
        System.out.println("명언 : ");
        String newContent = scan.nextLine();

        System.out.println("작가(기존): " + modifyWise.getAuthor());
        System.out.println("작가 : ");
        String newAuthor = scan.nextLine();

        // wiseList.modifyWise(id, newContent, newAuthor);
        fileProgram.updateWiseFile(id, newAuthor, newContent);
    }

    // 빌드 명령어
    // data.json 파일의 내용을 갱신해야 합니다.
    // [file1, file3, file2,...] 형태로 (Json) 양식으로 만들어야 함.
    public void build() {
        fileProgram.buildWiseDataFile();
        System.out.println("data.json 파일이 갱신되었습니다.");
    }
}
