package org.ll.wiseSaying;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class WSayingManager {

    ArrayList<WSaying> wSayingList=new ArrayList<WSaying>();
    private int wsCounter=0;


    //생성자: 파일에서 구조체 로드
    public WSayingManager(ArrayList<WSaying> wSayingList) throws FileNotFoundException
    {
        this.wSayingList=wSayingList;
    }

    //등록
    WSaying create(String author, String content){
        WSaying ws=new WSaying(++wsCounter,author,content);

        wSayingList.add(ws);
        return ws;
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
    void delete(WSaying wSaying){
        wSayingList.remove(wSaying);
    }

    //탐색 및 유효성  검사
    WSaying searchById(int num){
        WSaying wsaying=wSayingList.stream().filter(w->w.getId()==num).findFirst().orElse(null);

        return wsaying;
    }

    int getWsCounter(){
        return wsCounter;
    }

    void setWsCounter(int lastId){
        this.wsCounter=lastId;
    }
}

