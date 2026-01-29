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

			} else if (cmd.equals("목록")) {
				System.out.println("번호 / 작가 / 명언");
				System.out.println("----------------------");

				// 파일 순회 조회
				for (int id = sayingId; id >= 1; id--) {
					Path path = baseDir.resolve(id + ".json");

					if (!Files.exists(path))
						continue; // 삭제된 id 스킵

					String content = Files.readString(path);
					WiseSaying ws = fromJson(content); // 객체화

					System.out.println(ws.sayingId + " / " + ws.author + " / " + ws.saying);
				}

			} else if (cmd.startsWith("삭제?id=")) {
				int deletedId = Integer.parseInt(cmd.substring("삭제?id=".length()));

				Path deletedPath = baseDir.resolve(deletedId + ".json");
				if (!Files.exists(deletedPath)) {
					System.out.println(deletedId + "번 명언은 존재하지 않습니다.");
				} else {
					Files.deleteIfExists(deletedPath);
					System.out.println(deletedId + "번 명언이 삭제되었습니다.");
				}

			} else if (cmd.startsWith("수정?id=")) {
				int modifiedId = Integer.parseInt(cmd.substring("수정?id=".length()));

				Path modifiedPath = baseDir.resolve(modifiedId + ".json");

				if (!Files.exists(modifiedPath)) {
					System.out.println(modifiedId + "번 명언은 존재하지 않습니다.");
				} else {
					String content = Files.readString(modifiedPath);
					WiseSaying ws = fromJson(content); // 객체화

					// 입력
					System.out.println("명언(기존) : " + ws.saying);
					System.out.print("명언 : ");
					ws.saying = sc.nextLine();

					System.out.println("작가(기존) : " + ws.author);
					System.out.print("작가 : ");
					ws.author = sc.nextLine();

					Files.writeString(modifiedPath, toJson(ws));
				}

			} else if (cmd.equals("빌드")) {
				// data.json 파일 생성
				Path dataJsonPath = Paths.get("data.json"); // 경로

				StringBuilder sb = new StringBuilder();
				sb.append("[\n");

				boolean first = true;

				for (int id = 1; id <= sayingId; id++) {
					Path path = baseDir.resolve(id + ".json");

					if (!Files.exists(path))
						continue; // 삭제된 id 스킵

					String content = Files.readString(path).trim(); // 파일 불러오기
					String indented = content
						.replace("\r\n", "\n  ")
						.replace("\n", "\n  ");

					if (!first) {
						sb.append(",\n");
					}
					sb.append("  ").append(indented);
					first = false;
				}
				sb.append("\n]");

				Files.writeString(dataJsonPath, sb.toString());
				System.out.println("data.json 파일의 내용이 갱신되었습니다.");

			} else {
				System.out.println("존재하지 않는 명령어입니다.");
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

	static WiseSaying fromJson(String json) {
		json = json.trim();

		json = json.substring(1, json.length() - 1); // { } 제거
		String[] lines = json.split(",\n"); // 필드별 분리

		int id = 0;
		String content = "";
		String author = "";

		for (String line : lines) {
			line = line.trim();

			if (line.startsWith("\"id\"")) {
				id = Integer.parseInt(line.split(":")[1].trim());
			} else if (line.startsWith("\"content\"")) {
				content = line.split(":")[1].trim()
					.replace("\"", ""); // 문자열의 \" 지우기
			} else if (line.startsWith("\"author\"")) {
				author = line.split(":")[1].trim()
					.replace("\"", "");
			}
		}

		return new WiseSaying(id, content, author);
	}
}
