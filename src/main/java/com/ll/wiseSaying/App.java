package com.ll.wiseSaying;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    WiseController controller = new WiseController(br);

    public void run() throws IOException {

        init();

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");

            String input = br.readLine();

            String[] inputBit = input.split("\\?", 2);
            String action = inputBit[0];
            int id = 0;
            if (inputBit.length > 1) {
                id = Integer.parseInt(inputBit[1].replace("id=", ""));
            }

            switch (action) {
                case "종료" -> {
                    return;
                }
                case "등록" -> controller.wiseWrite();
                case "목록" -> controller.wiseList();
                case "수정" -> controller.wiseModify(id);
                case "삭제" -> controller.wiseDelete(id);
                case "빌드" -> controller.wiseBulid();
                default -> {
                }

            }
        }

    }

    public void init() {
        controller.init();
    }
}
