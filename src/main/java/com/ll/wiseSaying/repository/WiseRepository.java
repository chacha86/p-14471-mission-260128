package com.ll.wiseSaying.repository;

import com.ll.wiseSaying.entity.WiseSaying;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WiseRepository {
    private List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastid = 0;
    private String path = "db/wiseSaying";
    private String idFileName = "lastId.txt";

    public WiseSaying save(WiseSaying wiseSaying) {


        if(wiseSaying.getId()==0){
            wiseSaying.setId(++lastid);
            wiseSayings.add(wiseSaying);
            wiseSaying.setCreateDate(LocalDateTime.now());

            updateIdToFile(lastid);
        }
        wiseSaying.setModifyDate(LocalDateTime.now());

        String fileContent = wiseSaying.toJson();
        saveToFIle(wiseSaying.getId(), fileContent);

        return wiseSaying;
    }

    private void updateIdToFile(int id) {
        String filePath = this.path + "/" + this.idFileName;
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write(String.valueOf(id));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void saveToFIle(int id, String fileContent) {

        String fileName = id + ".json";
        String filePath = this.path + "/" + fileName;
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write(fileContent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void init() {
        //db폴더 생성
        File folder = new File(this.path);
        String idFilePath = this.path + "/" + this.idFileName;
        File idFile = new File(idFilePath);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        //lastid 설정
        if (idFile.exists()) {
            try {
                String content = Files.readString(Paths.get(idFilePath)).trim();
                this.lastid = Integer.parseInt(content);
            } catch (IOException e) {
                this.lastid = 0;
            }
        }

        //db폴더내 존재하는 명언 객체로 생성 후 리스트 추가
        File[] files = folder.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.getName().endsWith(".json")&&!file.getName().startsWith("data")) {
                    try {
                        String json = Files.readString(file.toPath());
                        wiseSayings.add(jsonToWiseSaying(json));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

    }

    private WiseSaying jsonToWiseSaying(String json) {
        int id = Integer.parseInt(extractValue(json, "\"id\"\\s*:\\s*(\\d+)"));
        String content = extractValue(json, "\"content\"\\s*:\\s*\"([^\"]*)\"");
        String author = extractValue(json, "\"author\"\\s*:\\s*\"([^\"]*)\"");
        // 날짜 정규식 추가 (yyyy-MM-dd HH:mm:ss 형식 대응)
        String createDateStr = extractValue(json, "\"createDate\"\\s*:\\s*\"([^\"]*)\"");
        String modifyDateStr = extractValue(json, "\"modifyDate\"\\s*:\\s*\"([^\"]*)\"");

        // 문자열을 LocalDateTime으로 변환
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime createDate = LocalDateTime.parse(createDateStr, formatter);
        LocalDateTime modifyDate = LocalDateTime.parse(modifyDateStr, formatter);

        return new WiseSaying(id, content, author, createDate, modifyDate);
    }

    private String extractValue(String json, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";

    }

    public List<WiseSaying> findAll() {
        return wiseSayings;

    }

    public WiseSaying findById(int id) {
        for (WiseSaying wiseSaying : wiseSayings) {
            if (wiseSaying.getId() == id) {
                return wiseSaying;
            }
        }

        return null;
    }

//    public void update(int id, String content, String author) {
//        WiseSaying wiseSaying = findById(id);
//        if (wiseSaying != null) {
//            wiseSaying.setAuthor(author);
//            wiseSaying.setContent(content);
//            String fileContent = wiseSaying.toJson();
//            saveToFIle(id, fileContent);
//        }
//    }

    public void delete(int id) {
        WiseSaying wiseSaying = findById(id);
        if (wiseSaying != null) {
            wiseSayings.remove(wiseSaying);

            String path = this.path + "/" + id + ".json";
            File file = new File(path);

            if (file.exists()) {
                file.delete();
            }

        }
    }

    public void build() {
        String filePath = this.path+"/data.json";

        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for(int i=0;i<wiseSayings.size();i++){
            WiseSaying ws = wiseSayings.get(i);
            sb.append("    ").append(ws.toJson());

            if(i!=wiseSayings.size()-1){
                sb.append(",\n");
            }

        }
        sb.append("\n]");

        try (FileWriter fw = new FileWriter(filePath)){
            ;fw.write(sb.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
