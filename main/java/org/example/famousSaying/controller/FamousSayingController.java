package org.example.famousSaying.controller;

import org.example.global.Rq;
import org.example.famousSaying.entity.FamousSaying;
import org.example.famousSaying.service.FamousSayingService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class FamousSayingController {
    private final Scanner scanner = new Scanner(System.in);
    private final FamousSayingService famousSayingService = new FamousSayingService();

    public void deleteFamousSaying(Rq rq) {
        int id = rq.getParamAsInt("id", -1);
        if (id == -1) {
            System.out.println("id를 제대로 입력해주세요");
            return;
        }
        if(famousSayingService.delete(id)) System.out.println(id + "번 명언이 삭제 되었습니다.");
        else System.out.println(id+"번 명언은 존재하지 않습니다.");
    }

    public void updateFamousSaying(Rq rq) {
        int id = rq.getParamAsInt("id", -1);
        if (id == -1) {
            System.out.println("id를 제대로 입력해주세요");
            return;
        }
        Optional<FamousSaying> famousSaying = famousSayingService.findById(id);
        if (famousSaying.isEmpty()) {
            System.out.println(id+"번 명언은 존재하지 않습니다.");
            return;
        }
        System.out.println("명언(기존) : " + famousSaying.get().getContent());
        System.out.print("명언 : ");
        String content = scanner.nextLine();
        System.out.println("작가(기존) : "+ famousSaying.get().getAuthor());
        System.out.print("작가 : ");
        String author = scanner.nextLine();
        famousSayingService.update(famousSaying.get(), content, author);
    }

    public void printFamousSayings() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        List<FamousSaying> famousSayings = famousSayingService.findAll();
        for (int i = famousSayings.size() - 1; i >= 0; i--) {
            System.out.println(famousSayings.get(i).getId() + " / " + famousSayings.get(i).getAuthor() + " / " + famousSayings.get(i).getContent());
        }
    }

    public void createFamousSaying() {
        System.out.print("명언 : ");
        String content = scanner.nextLine();
        System.out.print("작가 : ");
        String author = scanner.nextLine();
        FamousSaying famousSaying = famousSayingService.create(content, author);
        System.out.println(famousSaying.getId()+"번 명언이 등록되었습니다.");
    }

    public void createJsonBuildFile() {
        famousSayingService.createJsonBuildFile();
        System.out.println("data.json 파일의 내용이 갱신되었습니다.");
    }
}
