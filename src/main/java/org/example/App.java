package org.example;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class App {
    private WSayingManager wsManager=new WSayingManager();
    private Scanner sc = new Scanner(System.in);
    private String command;
    private FileInputStream fileInputStream = new FileInputStream("db/wiseSaying/lastId.txt");
    private String[] parseCommand;

    public App() throws FileNotFoundException {
    }

    public void run(){
        System.out.println("== 명언 앱 ==");

        do {
            System.out.print("명령)");
            command = sc.nextLine();

            //코드 파싱
            parseCommand = parseCommand(command);

            switch (parseCommand[0]) {
                case "등록" -> actionCreate();
                case "목록" -> actionRead();
                case "수정" -> actionModify();
                case "삭제" -> actionDelete();
                case "빌드" -> {continue;
                }
                case "종료" -> {
                    return;
                }
                default -> {
                    System.out.print(parseCommand[0]);
                    System.out.println("[ 등록 | 목록 | 수정 | 삭제 | 빌드 ] -- 택1");
                }
            }
        }while(true);
    }


    String[] parseCommand(String command){

        return command.split("\\?|=");

    }



    void actionCreate(){

        System.out.print("명언 : ");
        String content=sc.nextLine();

        System.out.print("작가 : ");
        String author=sc.nextLine();

        wsManager.create(author,content);

        System.out.printf("%d번 명언이 등록되었습니다.\n", wsManager.getWsCounter());

    }

    void actionRead(){
        System.out.println("번호 / 작가 / 명언 ");
        System.out.println("-------------------------");

        wsManager.read().forEach(ws->System.out.printf("%s / %s / %s\n", ws.getId(), ws.getAuthor(),ws.getContent()));
    }

    void actionModify(){
        if(parseCommand.length<3){
            System.out.println("\"수정?id=1\", \"등록\" 과 같은 형식으로 작성해주세요.");
            return;
        }
        //id로 객체 탐색
        WSaying ws=wsManager.searchById(Integer.parseInt(parseCommand[2]));
        if(ws==null){
            System.out.printf("id %s 번은 존재하지 않습니다\n",parseCommand[2]);
            return;
        }

        String newContent;
        String newAuthor;

        //명언수정사항
        System.out.printf("명언(기존) : %s\n", ws.getContent());
        System.out.print("명언 : ");
        newContent=sc.nextLine();

        //작가수정사항
        System.out.printf("작가(기존) : %s\n", ws.getAuthor());
        System.out.print("작가 : ");
        newAuthor= sc.nextLine();

        //명언 객체 수정
        wsManager.modify(ws, newAuthor,newContent);

        System.out.printf("%d번 명언이 수정되었습니다.\n",ws.getId());

    }

    void actionDelete(){
        if(parseCommand.length<3){
            System.out.println("\"삭제?id=1\", \"등록\" 과 같은 형식으로 작성해주세요.");
            return;
        }
        WSaying ws=wsManager.searchById(Integer.parseInt(parseCommand[2]));
        if(ws!=null){
            wsManager.delete(ws);
        }
        else{
            System.out.printf("id %s 번은 존재하지 않습니다\n",parseCommand[2]);
            return;
        }

    }
}
