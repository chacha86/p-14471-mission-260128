package org.example.global;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Rq {
    private String command;
    private Map<String, String> paramMap = new HashMap<>();

    public Rq(String input) {
        String[] commandBits = input.split("\\?");
        command = commandBits[0];
        String params = commandBits.length > 1 ? commandBits[1] : "";

        //params = id=1&asd=1
        String[] paramBits = params.split("&");

        paramMap = Arrays.stream(paramBits)
                .map(param -> param.split("="))
                .filter(param -> param.length == 2)
                .collect(Collectors.toMap(
                        bits-> bits[0],
                        bits -> bits[1]
                ));
    }

    public String getCommand() {
        return command;
    }

    public String getParam(String key) {
        return paramMap.get(key);
    }

    public int getParamAsInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(paramMap.get(key));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
