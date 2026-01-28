package org.example;

import org.example.domain.Wise2Program;
import org.example.global.Reader;
import org.example.global.Request;

public class WiseApp {
    public static Reader.FastReader scan = new Reader.FastReader();
    private Wise2Program wiseProgram;

    public void run() {
        // init
        wiseProgram = new Wise2Program(scan);

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.println("명령");
            String command = scan.nextLine();

            Request request = new Request(command); // action = 삭제, param = {id=1}
            String action = request.getAction();

            switch (action) {
                case "종료" -> {
                    wiseProgram.exit();
                    return;
                }
                case "등록" -> wiseProgram.addWise();
                case "목록" -> wiseProgram.getAllWise();
                case "삭제" -> wiseProgram.deleteWise(request);
                case "수정" -> wiseProgram.modifyWise(request);
                case "빌드" -> wiseProgram.build();
                default -> {
                    System.out.println("존재하지 않는 명령어입니다.");
                    // return; - 테스트 시 명령어 잘못 써도 계속 명령어 쓸 수 있도록 수정
                }
            }
        }
    }
}
