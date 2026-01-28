package org.example.global;

import java.util.HashMap;
import java.util.Map;

public class Request {
    private String url;
    private String action;
    private Map<String, String> params;

    public Request(String url) {
        this.url = url;
        this.params = new HashMap<>();
        parse();
    }

    // 삭제?id=1 수정?id=1
    private void parse() {
        String[] urlBits = url.split("\\?", 2);
        this.action = urlBits[0]; // 예를 들어 수정

        // 파라미터가 있을 때만 처리
        if (urlBits.length > 1) {
            String[] paramBits = urlBits[1].split("&");
            for (String bit : paramBits) {
                String[] keyValue = bit.split("=", 2);
                if (keyValue.length == 2) {
                    params.put(keyValue[0], keyValue[1]); // 예를 들어 "id" , "1" 이런 식으로
                }
            }
        }
    }

    // 명령어 return
    public String getAction() {
        return action;
    }

    // 파라미터 return
    public Long getParam(String key) {
        try {
            return Long.parseLong(params.get(key));
        } catch (NumberFormatException | NullPointerException e) {
            return null;
        }
    }
}
