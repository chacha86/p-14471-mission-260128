package com.ll.global;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Rq {
    private String action;
    private Map<String, String> params;

    //param값 분할 후 map자료에 저장
    public Rq(String input) {
        params = new HashMap<>();

        String[] inputBits = input.split("\\?", 2);
        this.action = inputBits[0];

        if (inputBits.length == 1) return;

        Arrays.stream(inputBits[1].split("&"))
                .map(param->param.split("=",2))
                .filter(bits-> bits.length==2)
                .forEach(bits->params.put(bits[0],bits[1]));

    }
    //명령어 반환
    public String getAction(){
        return action.trim();
    }

    //value 값 반환
    public String getParam(String paramName, String defaaultValue){
        if(params.containsKey(paramName))return params.get(paramName);
        return defaaultValue;
    }

    //value 값 int형으로 반환
    public int getIntParam(String paramName, int defaultValue){
        try{
            return Integer.parseInt(params.get(paramName));
        }catch(NumberFormatException e){
            return defaultValue;
        }
    }
}
