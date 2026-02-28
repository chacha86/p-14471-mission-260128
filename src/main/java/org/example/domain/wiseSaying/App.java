package org.example.domain.wiseSaying;

import org.example.domain.wiseSaying.controller.SystemController;
import org.example.domain.wiseSaying.controller.WiseSayingController;

import java.util.Scanner;

public class App {
    Scanner sc = new Scanner(System.in);
    WiseSayingController wiseSayingController = new WiseSayingController();

    public void run() {
        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            // 종료
            if (cmd.equals("종료")) {
                SystemController.exit();
                break;
            }

            // 등록
            else if (cmd.equals("등록")) {
                wiseSayingController.actionWrite(sc);
            }

            // 목록
            else if (cmd.equals("목록")) {
                wiseSayingController.actionList();
            }

            // 삭제
            else if (cmd.startsWith("삭제")) {
                int deleteId = Integer.parseInt(cmd.substring("삭제?id=".length()));
                wiseSayingController.actionDelete(deleteId);
            }

            // 수정
            else if (cmd.startsWith("수정?id=")) {
                int modifyId = Integer.parseInt(cmd.substring("수정?id=".length()));
                wiseSayingController.actionModify(modifyId, sc);
            }

            // 빌드
            else if (cmd.equals("빌드")) {
                wiseSayingController.actionBuild();
            }

        }
    }
}
