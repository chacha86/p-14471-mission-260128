package com.ll.wiseSaying;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WiseController {
    private BufferedReader br;

    WiseService service = new WiseService();

    public WiseController(BufferedReader br) {
        this.br = br;
    }

    public void wiseWrite() throws IOException {
        System.out.print("명언 : ");
        String content = br.readLine();
        System.out.print("작가 : ");
        String author = br.readLine();

        int id = service.write(content, author);

        System.out.println(id + "번 명언이 등록되었습니다.");


    }

    public void wiseList() {
        List<WiseSaying> wiseSayings = service.findAll();

        System.out.println("번호 / 작가 / 명언");
        System.out.println("=====================");

        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            System.out.println(wiseSayings.get(i).toString());
        }
    }

    public void wiseModify(int id) throws IOException {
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

        service.update(id, content, author);
    }

    public void wiseDelete(int id) {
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
