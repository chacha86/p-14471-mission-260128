package com.ll.wiseSaying.controller;

import com.ll.global.AppContext;
import com.ll.global.Rq;
import com.ll.wiseSaying.entity.WiseSaying;
import com.ll.wiseSaying.service.WiseService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class WiseController {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    WiseService service = AppContext.wiseService;

    public void wiseWrite() throws IOException {
        System.out.print("명언 : ");
        String content = br.readLine();
        System.out.print("작가 : ");
        String author = br.readLine();

        int id = service.write(content, author).getId();

        System.out.println(id + "번 명언이 등록되었습니다.");


    }

    public void wiseList() {
        List<WiseSaying> wiseSayings = service.findAll();

        System.out.println("번호 / 작가 / 명언 / 작성일 / 수정일");
        System.out.println("======================================");


        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            System.out.println(wiseSayings.get(i).toString());
        }
    }

    public void wiseModify(Rq rq) throws IOException {
        int id = rq.getIntParam("id", -1);

        if (id == -1) {
            System.out.println("id를 제대로 입력해주세요");
            return;
        }
        WiseSaying wiseSaying = service.findById(id);

        if (wiseSaying == null) {
            System.out.println(id + "번 명언이 존재하지 않습니다.");
            return;
        }

        System.out.println("명언(기존) : " + wiseSaying.getContent());
        System.out.print("명언 : ");
        String content = br.readLine();
        System.out.println("작가(기존) : " + wiseSaying.getAuthor());
        System.out.print("작가 : ");
        String author = br.readLine();

        service.update(wiseSaying, content, author);
    }

    public void wiseDelete(Rq rq) {
        int id = rq.getIntParam("id", -1);
        if (id == -1) {
            System.out.println("id를 제대로 입력해주세요");
            return;
        }

        WiseSaying wiseSaying = service.findById(id);

        if (wiseSaying == null) {
            System.out.println(id + "번 명언이 존재하지 않습니다.");
            return;
        }

        service.delete(id);
        System.out.println(id + "번 명언이 삭제되었습니다.");
    }

    public void init() {
        service.init();
    }

    public void wiseBulid() {
        service.build();
        System.out.println("data.json 파일의 내용이 갱신되었습니다.");
    }
}
