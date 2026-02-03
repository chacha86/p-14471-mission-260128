package org.example;

import java.io.File;

public class FileSaver {
    ObjectMapper mapper = new ObjectMapper();

mapper.writerWithDefaultPrettyPrinter()
        .writeValue(new File("db/wiseSaying/1.json"), ws);
}
