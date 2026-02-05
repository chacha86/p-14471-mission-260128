import java.util.Scanner;

public class App {
    private Scanner sc =  new Scanner(System.in);
    private WiseSaying[] storage =  new WiseSaying[10];
    private int lastId  = 0;
    private int lastIdx = -1;

    public void run () {
        System.out.println("==명언 앱==");

        while (true) {
            System.out.print("명령) ");
            String cmd =  sc.nextLine();

            if (cmd.equals("종료")) {
                System.out.println("명언앱이 종료되었습니다.");
                break;
            } else if (cmd.equals("등록")) {
                actionAdd();
            } else if (cmd.equals("목록")) {
                actionList();
            } else if (cmd.startsWith("삭제")) {
                actionDelete(cmd);
            } else if (cmd.startsWith("수정")) {
                actionModify(cmd);
            }
        }
    }

    // 등록 기능
    private void actionAdd() {
        System.out.print("명언: ");
        String content  = sc.nextLine();
        System.out.print("작가: ");
        String author = sc.nextLine();

        add(content, author);
        System.out.println(lastId + "번 명언이 등록 되었습니다.");
    }

    private void add(String content, String author) {
        WiseSaying ws = new WiseSaying(++lastId, content, author);
        storage[++lastIdx] = ws;
    }

    // 목록 기능
    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("-----------------------");

        WiseSaying[] itemsForList = getItemsInReverse();

        for (WiseSaying item : itemsForList) {
            System.out.printf("%d / %s / %s\n", item.getId(), item.getAuthor(), item.getContent());
        }
    }

    private WiseSaying[] getItemsInReverse() {
        WiseSaying[] reversedItems = new WiseSaying[lastIdx + 1];
        int targetIdx = 0;

        for (int i = lastIdx; i >= 0; i--) {
            reversedItems[targetIdx++] = storage[i];
        }
        return reversedItems;
    }

    // 삭제 기능
    private void actionDelete(String cmd) {
        int id = parseIdFromCmd(cmd);
        boolean success = delete(id);

        if (!success) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
        }
        else System.out.println(id + "번 명언이 삭제 되었습니다.");
    }

    private boolean delete(int id) {
        int foundItem = findIndexById(id);
        if (foundItem == -1) {
            return false;
        }
        for (int i = foundItem; i < lastIdx; i++) {
            storage[i] = storage[i + 1];
        }
        storage[lastIdx--] = null;
        return true;
    }

    // 수정 기능
    private void actionModify(String cmd) {
        int id = parseIdFromCmd(cmd);
        WiseSaying foundItem = findById(id);

        if (foundItem == null) {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }

        System.out.println("명언(기존): " + foundItem.getContent());
        System.out.print("명언: ");
        String newContent = sc.nextLine();

        System.out.println("작가(기존): " +  foundItem.getAuthor());
        System.out.print("작가: ");
        String newAuthor = sc.nextLine();

        modify(foundItem, newContent, newAuthor);
    }

    private void modify(WiseSaying ws, String newContent, String newAuthor) {
        ws.setContent(newContent);
        ws.setAuthor(newAuthor);
    }

    // 공통 도구 1 - 명령어에서 숫자 ID만 추출
    private int parseIdFromCmd(String cmd) {
        return Integer.parseInt(cmd.split("=")[1]);
    }

    // 공통 도구 2 - ID로 배열 내 인덱스 찾기
    private int findIndexById(int id) {
        for (int i = 0; i <= lastIdx; i++) {
            if (storage[i] != null && storage[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private WiseSaying findById(int id) {
        int idx = findIndexById(id);
        return (idx == -1) ? null : storage[idx];
    }
}
