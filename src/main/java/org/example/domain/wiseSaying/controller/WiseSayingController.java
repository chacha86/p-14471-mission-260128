package org.example.domain.wiseSaying.controller;

import org.example.domain.wiseSaying.entity.WiseSaying;
import org.example.domain.wiseSaying.service.WiseSayingService;

import java.util.List;
import java.util.Scanner;

public class WiseSayingController {
    WiseSayingService wiseSayingService = new WiseSayingService();

    // 등록
    public void actionWrite(Scanner sc) {
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();
        WiseSaying savedWiseSaying = wiseSayingService.write(content, author);
        System.out.println("%d번 명언이 등록되었습니다.".formatted(savedWiseSaying.getId()));
    }

    // 목록
    public void actionList() {
        List<WiseSaying> savedList = wiseSayingService.list();

        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        // 역순 출력
        for (int i = savedList.size() - 1; i >= 0; i--) {
            WiseSaying ws = savedList.get(i);
            System.out.println("%d / %s / %s".formatted(ws.getId(), ws.getAuthor(), ws.getContent()));
        }
    }

    // 삭제
    public void actionDelete(int deleteId) {
        boolean isFound = wiseSayingService.delete(deleteId);

        // 명언을 찾지 못했다면
        if (!isFound) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(deleteId));
            return;
        }

        System.out.println("%d번 명언이 삭제되었습니다.".formatted(deleteId));
    }

    // 수정
    public void actionModify(int modifyId, Scanner sc) {
        // 수정할 기존 명언 찾아오기
        WiseSaying originalWiseSaying = wiseSayingService.findById(modifyId);

        // 수정할 명언이 존재하지 않으면
        if (originalWiseSaying == null) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(modifyId));
            return;
        }

        System.out.println("명언(기존) : %s".formatted(originalWiseSaying.getContent()));
        System.out.print("명언 : ");
        String newContent = sc.nextLine();
        System.out.println("작가(기존) : %s".formatted(originalWiseSaying.getAuthor()));
        System.out.print("작가 : ");
        String newAuthor = sc.nextLine();

        wiseSayingService.modify(modifyId, newContent, newAuthor);
    }

    // 빌드
    public void actionBuild() {
        wiseSayingService.build();
        System.out.println("data.json 파일의 내용이 갱신되었습니다.");
    }
}
