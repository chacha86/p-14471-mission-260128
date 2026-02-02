package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;

public class App {
    private final static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static List<WiseSaying> wsList = new ArrayList<>();
    private static Path dbPath = Path.of("db", "wiseSaying");
    private static final String LAST_ID_FILE_NAME = "lastId.txt";
    private static final String WISE_SAYING_FILE_REGEXP = "^[0-9]*.json$";
    private static final String DATA_FILE_NAME = "data.json";

    public static void main(String[] args) throws IOException {
        System.out.println("== 명언 앱 ==");
        while (true) {
            System.out.print("명령) ");
            String input = br.readLine();

            if (input.compareTo("종료") == 0) {
                return;
            } else if (input.compareTo("등록") == 0) {
                System.out.print("명언 : ");
                String content = br.readLine();
                System.out.print("작가 : ");
                String author = br.readLine();

                int lastId = 1;
                Path lastIdPath = dbPath.resolve(LAST_ID_FILE_NAME);
                if (Files.exists(lastIdPath)) {
                    String lastIdStr = Files.readString(lastIdPath);
                    lastId = Integer.parseInt(lastIdStr) + 1;
                } else {
                    Files.createDirectories(dbPath);
                }

                WiseSaying ws = new WiseSaying(lastId, content, author);
                wsList.add(ws);

                Files.writeString(lastIdPath, String.valueOf(lastId));
                Files.writeString(dbPath.resolve(lastId + ".json"), ws.toJsonStr());

                System.out.println(lastId + "번 명언이 등록되었습니다.");
            } else if (input.compareTo("목록") == 0) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");
                if (Files.notExists(dbPath)) {
                    continue;
                }

                try (Stream<Path> paths = Files.list(dbPath)) {
                    paths.filter(Files::isRegularFile)
                            .filter(p -> p.getFileName().toString().matches(WISE_SAYING_FILE_REGEXP))
                            .sorted(Comparator.comparing(
                                    p -> p.getFileName().toString(),
                                    Comparator.reverseOrder()))
                            .forEach(p -> {
                                WiseSaying ws = loadWiseSaying(p);
                                if (ws != null) {
                                    System.out.println(ws.getInfo());
                                }
                            });
                }
            } else if (input.startsWith("삭제")) {
                int id = getIdFromInput(input);
                if (id == -1) {
                    System.out.println("잘못된 형식입니다.");
                    continue;
                }

                Path p = getWiseSayingPath(id);
                if (!Files.deleteIfExists(p)) {
                    System.out.println(id + "번 명언은 존재하지 않습니다");
                    continue;
                }

                System.out.println(id + "번 명언이 삭제되었습니다.");
            } else if (input.startsWith("수정")) {
                int id = getIdFromInput(input);
                if (id == -1) {
                    System.out.println("잘못된 형식입니다.");
                    continue;
                }

                Path p = getWiseSayingPath(id);
                WiseSaying ws = loadWiseSaying(p);
                if (ws == null) {
                    System.out.println(id + "번 명언은 존재하지 않습니다");
                    continue;
                }

                System.out.println("명언(기존) : " + ws.getContent());
                System.out.print("명언 : ");
                ws.setContent(br.readLine());
                System.out.println("작가(기존) : " + ws.getAuthor());
                System.out.print("작가 : ");
                ws.setAuthor(br.readLine());
            } else if (input.compareTo("빌드") == 0) {
                AtomicBoolean isFirst = new AtomicBoolean(true);

                BufferedWriter bw = Files.newBufferedWriter(dbPath.resolve(DATA_FILE_NAME));
                bw.write("[");
                bw.newLine();

                try (Stream<Path> paths = Files.list(dbPath)) {
                    paths.filter(Files::isRegularFile)
                            .filter(p -> p.getFileName().toString().matches(WISE_SAYING_FILE_REGEXP))
                            .sorted(Comparator.comparing(
                                    p -> p.getFileName().toString(),
                                    Comparator.reverseOrder()))
                            .forEach(p -> {
                                WiseSaying ws = loadWiseSaying(p);
                                if (ws != null) {
                                    try {
                                        if (!isFirst.get()) {
                                            bw.write(",");
                                            bw.newLine();
                                        }
                                        String indented = "  " + ws.toJsonStr().replaceAll("\n", "\n  ").strip();
                                        bw.write(indented);
                                        isFirst.set(false);
                                    } catch (IOException e) {
                                    }
                                }
                            });
                }

                bw.newLine();
                bw.write("]");
                bw.flush();
                bw.close();

                System.out.println("data.json 파일의 내용이 갱신되었습니다.");
            }
        }
    }

    private static int getIdFromInput(String input) {
        String[] inputs = input.split("\\?id=");

        if (inputs.length < 2) {
            return -1;
        }

        int id;
        try {
            id = Integer.parseInt(inputs[1]);
        } catch (NumberFormatException e) {
            return -1;
        }
        return id;
    }

    private static WiseSaying loadWiseSaying(Path p) {
        if (Files.notExists(p)) {
            return null;
        }

        String wsJsonStr = null;
        try {
            wsJsonStr = Files.readString(p);
        } catch (IOException e) {
            return null;
        }
        if (wsJsonStr.isEmpty()) {
            return null;
        }

        WiseSaying ws = WiseSaying.fromJsonStr(wsJsonStr);
        return ws;
    }

    private static Path getWiseSayingPath(int id) {
        return dbPath.resolve(id + ".json");
    }

}

class WiseSaying {
    private int id;
    private String content;
    private String author;

    public WiseSaying(int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }

    public String getInfo() {
        return this.id + " / " + this.author + " / " + this.content;
    }

    public String toJsonStr() {
        return """
                {
                  "id": %d,
                  "content": "%s",
                  "author": "%s"
                }""".formatted(this.id, this.content, this.author);
    }

    public static WiseSaying fromJsonStr(String jsonStr) {
        int id = 0;
        String content = "";
        String author = "";

        for (String s : jsonStr.split("\n")) {
            s = s.trim();
            if (s.startsWith("\"id\"")) {
                id = Integer.parseInt(s.replaceAll("[^0-9]", ""));
            } else if (s.startsWith("\"content\"")) {
                content = s.substring(s.indexOf(":") + 3, s.length() - 2);
            } else if (s.startsWith("\"author\"")) {
                author = s.substring(s.indexOf(":") + 3, s.length() - 1);
            }
        }

        return new WiseSaying(id, content, author);
    }

    public int getId() {
        return this.id;
    }

    public String getContent() {
        return this.content;
    }

    public String getAuthor() {
        return this.author;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}