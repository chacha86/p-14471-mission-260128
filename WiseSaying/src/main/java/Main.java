import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		int sayingId = 0; // 명언 id

		// wiseSaying 디렉토리
		Path baseDir = Paths.get("db/wiseSaying");

		// lastId.txt 파일 생성
		Path lastIdPath = baseDir.resolve("lastId.txt"); // 경로 합치기
		Files.createDirectories(lastIdPath.getParent()); // 폴더 생성

		if (!Files.exists(lastIdPath)) { // 파일이 없을 경우 파일 생성
			Files.writeString(lastIdPath, "0");
			sayingId = 0;
		} else { // 파일이 있을 경우 sayingId 갱신
			String content = Files.readString(lastIdPath);
			sayingId = Integer.parseInt(content.trim());
		}

		System.out.println("== 명언 앱 ==");
		while (true) {
			System.out.print("명령) ");
			String cmd = sc.nextLine();

			if (cmd.equals("종료")) {
				break;
			} else if (cmd.equals("등록")) {
				System.out.print("명언 : ");
				String saying = sc.nextLine();

				System.out.print("작가 : ");
				String author = sc.nextLine();

				sayingId++; // id 증가
				WiseSaying wiseSaying = new WiseSaying(sayingId, saying, author);

				// 파일 저장
				Path wiseSayingPath = baseDir.resolve(sayingId + ".json"); // 경로 합치기
				String wiseSayingToJson = toJson(wiseSaying); // json 형태로 변경
				Files.writeString(wiseSayingPath, wiseSayingToJson);
				Files.writeString(lastIdPath, String.valueOf(sayingId));

				System.out.println(sayingId + "번 명언이 등록되었습니다.");

			}
		}
	}
	static String toJson(WiseSaying ws) {
		return "{\n" +
			"  \"id\": " + ws.sayingId + ",\n" +
			"  \"content\": \"" + ws.saying + "\",\n" +
			"  \"author\": \"" + ws.author + "\"\n" +
			"}";
	}
}
