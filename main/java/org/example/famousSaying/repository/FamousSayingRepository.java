package org.example.famousSaying.repository;

import org.example.famousSaying.entity.FamousSaying;
import org.example.standard.util.Util;

import java.nio.file.Path;
import java.util.*;


public class FamousSayingRepository {
    private static final String DIR_PATH = "db/famousSayings";
    private static final String LAST_ID_FILE = "db/famousSayings/lastid.txt";


    public boolean delete(int id) {
        return Util.file.delete(getPathById(id));
    }

    private String getPathById(int id) {
        return DIR_PATH + "/%d.json".formatted(id);
    }

    public Optional<FamousSaying> findById(int id) {
        String jsonStr = Util.file.get(getPathById(id), "");
        if(jsonStr.isBlank())
            return Optional.empty();
        return Optional.of(FamousSaying.fromMap(Util.json.toMap(jsonStr)));
    }

    public List<FamousSaying> findAll() {
        return Util.file.walkRegularFiles(DIR_PATH, "^\\d+\\.json$")
                .map(path -> Util.file.get(path.toString(), ""))
                .map(Util.json::toMap)
                .map(FamousSaying::fromMap)
                .sorted(Comparator.comparingInt(FamousSaying::getId))
                .toList();
    }

    public FamousSaying save(FamousSaying famousSaying) {
        if (famousSaying.isNew()) {
            increaseLastId();
            int lastId = getLastId();
            famousSaying.setId(lastId);
            String jsonStr = Util.json.toString(famousSaying.toMap());
            Util.file.set(getPathById(lastId), jsonStr);
            return famousSaying;
        }
        String jsonStr = Util.json.toString(famousSaying.toMap());
        Util.file.set(getPathById(famousSaying.getId()), jsonStr);
        return famousSaying;
    }

    private int getLastId() {
        return Util.file.getAsInt("%s/lastId.txt".formatted(DIR_PATH), 0);
    }

    private void increaseLastId() {
        Util.file.set("%s/lastId.txt".formatted(DIR_PATH), String.valueOf(getLastId() + 1));
    }

    public void build() {
        List<FamousSaying> famousSayings = findAll();
        List<Map<String, Object>> mapList = famousSayings.stream()
                .map(FamousSaying::toMap)
                .toList();

        String buildStr = Util.json.toString(mapList);
        Util.file.set("%s/data.json".formatted(DIR_PATH), buildStr);
    }
}
