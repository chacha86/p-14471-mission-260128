package org.ll.wiseSaying;

import java.io.*;
import java.util.ArrayList;

public class WSayingRepository {
    private final File dir=new File("db/wiseSaying");
    private final File lastIdFile=new File(dir,"lastId.txt");

    public void saveOne(WSaying ws)  {
        try {
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File file = new File(dir, ws.getId() + ".json");

            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(ws.toJson());
            bw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteOne(String id){
        File[] files = dir.listFiles();

        if (files != null) {
            for (File f : files) {
                if (f.getName().equals(id+".json")) {
                    f.delete();   // 파일 삭제
                }
            }
        }
    }

    public void buildAll(WSayingManager wsManager) throws IOException {
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File file = new File(dir, "data.json");
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        bw.write("[\n");
        ArrayList<WSaying> wsList= wsManager.read();

        for(int i=0;i<wsList.size();i++){
            bw.write(wsList.get(i).toJson());
            if(i==wsList.size()-1)
                break;
            bw.write(",");
        }

        bw.write("]");
        bw.close();
    }

    public static WSaying fromJson(String json) {
        json = json.replace("{", "").replace("}", "");

        String[] parts = json.split(",");

        int id = 0;
        String content = "";
        String author = "";

        for (String part : parts) {
            String[] kv = part.split(":", 2);
            String key = kv[0].replace("\"", "").trim();
            String value = kv[1].replace("\"", "").trim();

            if (key.equals("id")) id = Integer.parseInt(value);
            if (key.equals("content")) content = value;
            if (key.equals("author")) author = value;
        }

        return new WSaying(id, content, author);
    }

    public ArrayList<WSaying> loadAll() throws IOException {

        ArrayList<WSaying> wSayingArrayList = new ArrayList<>();

        if (!dir.exists()) {
            return wSayingArrayList;
        }

        File[] files = dir.listFiles();

        if (files == null) {
            return wSayingArrayList;
        }


        for (File file : files) {
            if (!file.getName().endsWith(".json")||file.getName().equals("data.json")) {
                continue;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            StringBuilder sb= new StringBuilder();
            String line;

            while((line=br.readLine())!=null){
                sb.append(line);
            }
            br.close();

            String json=sb.toString();

            if(json.isBlank())
                continue;
            WSaying ws = fromJson(json);
            wSayingArrayList.add(ws);
        }

        return wSayingArrayList;
    }

    public void setLastId(int lastId){

        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(lastIdFile));
            bw.write(Integer.toString(lastId));
            bw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public int loadLastId() throws IOException {
        if (lastIdFile == null || !lastIdFile.exists()) {
            return 0;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(lastIdFile))) {
            String line = br.readLine();

            if (line == null || line.isBlank()) {
                return 0;
            }

            return Integer.parseInt(line.trim());
        } catch (Exception e) {
            return 0; // 깨졌어도 앱은 살아야 함
        }
    }

}
