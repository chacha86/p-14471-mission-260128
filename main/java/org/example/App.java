package org.example;

import org.example.famousSaying.controller.FamousSayingController;
import org.example.global.Rq;
import org.example.global.system.controller.SystemController;

import java.io.IOException;
import java.util.Scanner;

public class App {
    private final FamousSayingController famousSayingController = new FamousSayingController();
    private final SystemController systemController = new SystemController();
    private final Scanner scanner = new Scanner(System.in);
    String command;

    public void run() throws IOException {
        System.out.println("== 명언 앱 ==");
        while (true) {
            System.out.print("명령) ");
            String input = scanner.nextLine();
            Rq rq = new Rq(input);
            command = rq.getCommand();

            switch (command){
                case "종료" -> systemController.exit();
                case "등록" -> famousSayingController.createFamousSaying();
                case "목록" -> famousSayingController.printFamousSayings();
                case "삭제" -> famousSayingController.deleteFamousSaying(rq);
                case "수정" -> famousSayingController.updateFamousSaying(rq);
                case "빌드" -> famousSayingController.createJsonBuildFile();
            }
        }
    }
}
