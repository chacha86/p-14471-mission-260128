package com.ll.global;

import com.ll.system.controller.SystemController;
import com.ll.wiseSaying.controller.WiseController;
import com.ll.wiseSaying.repository.WiseRepository;
import com.ll.wiseSaying.service.WiseService;


public class AppContext {

    public static WiseRepository wiseRepository = new WiseRepository();
    public static WiseService wiseService = new WiseService();
    public static WiseController wiseController = new WiseController();
    public static SystemController systemController = new SystemController();
}
