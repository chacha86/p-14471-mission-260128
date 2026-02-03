package org.example;

import java.util.ArrayList;

public class WSayingManager {

    ArrayList<WSaying> wSayingList=new ArrayList<WSaying>();
    private int wsCounter;

    WSayingManager(){
        this.wsCounter=0;
    }
    //등록
    void create(String author, String content){
        WSaying ws=new WSaying();

        ws.setAuthor(author);
        ws.setId(++wsCounter);
        ws.setContent(content);

        wSayingList.add(ws);
    }
    //조회
    ArrayList<WSaying> read(){
        return wSayingList;
    }

    //수정
    void modify(WSaying wsaying, String author, String content ){
        wsaying.setAuthor(author);
        wsaying.setContent(content);
    }

    //삭제
    void delete(WSaying wsaying){
        wSayingList.remove(wsaying);
    }
    //빌드

    //탐색 및 유효성  검사
    WSaying searchById(int num){
        WSaying wsaying=wSayingList.stream().filter(w->w.getId()==num).findFirst().orElse(null);

        if(wsaying!=null){
            return wsaying;
        }
        else return null;
    }

    int getWsCounter(){
        return wsCounter;
    }
}
