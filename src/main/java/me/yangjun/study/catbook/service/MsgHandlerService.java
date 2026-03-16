package me.yangjun.study.catbook.service;

import me.yangjun.study.catbook.entity.WeChatTextMessageReqVO;

public interface MsgHandlerService {
    void handle(WeChatTextMessageReqVO reqVO);
    void handle(WeChatTextMessageReqVO reqVO, String aiResult);
}
