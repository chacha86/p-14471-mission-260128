package com.ll;

import com.ll.global.AppContext;
import com.ll.global.Rq;
import com.ll.wiseSaying.controller.WiseController;
import com.ll.system.controller.SystemController;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    WiseController controller = AppContext.wiseController;
    SystemController systemController = AppContext.systemController;

    public void run() throws IOException {

        init();

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");

            String input = br.readLine();

            Rq rq = new Rq(input);

            switch (rq.getAction()) {
                case "종료" -> {
                    systemController.exit();
                    return;
                }
                case "등록" -> controller.wiseWrite();
                case "목록" -> controller.wiseList();
                case "수정" -> controller.wiseModify(rq);
                case "삭제" -> controller.wiseDelete(rq);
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
