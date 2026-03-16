package me.yangjun.study.catbook.controller;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.request.ResponseFormat;
import lombok.extern.slf4j.Slf4j;
import me.yangjun.study.catbook.entity.WeChatTextMessageReqVO;
import me.yangjun.study.catbook.entity.WeChatTextMessageRespVO;
import me.yangjun.study.catbook.service.BookAssistant;
import me.yangjun.study.catbook.service.MsgHandlerService;
import me.yangjun.study.catbook.util.Sha1Utils;
import org.apache.commons.lang3.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/wx/msg")
@Slf4j
public class DemoController {
    @Value("${wx.msg.token:wxToken}")
    private String token;

    @Autowired
    private MsgHandlerService msgHandlerService;

    @Autowired
    private ChatModel chatModel;

    @Autowired
    private BookAssistant bookAssistant;

    // 刚开始在微信开发者平台登记才需要验证的接口
    @GetMapping("pullMsg")
    public String check(@RequestParam("signature") String signature, @RequestParam("timestamp") String timestamp,
                        @RequestParam("nonce") String nonce, @RequestParam("echostr") String echostr) {
        List<String> params = new ArrayList<>();
        params.add(token);
        params.add(timestamp);
        params.add(nonce);
        Collections.sort(params);
        StringBuilder sb = new StringBuilder();
        params.forEach(sb::append);

        String msg = sb.toString();
        String hexMsg = Sha1Utils.sha1(msg);

        if (!Strings.CS.equals(signature, hexMsg)) {
            return "error";
        }
        return echostr;
    }

    @PostMapping(value = "pullMsg",
            consumes = {MediaType.TEXT_XML_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE)
    public WeChatTextMessageRespVO wx(@RequestBody WeChatTextMessageReqVO reqVO) {
        // ChatRequest chatRequest = ChatRequest.builder()
        //         .responseFormat(ResponseFormat.JSON)
        //         .messages(UserMessage.from(reqVO.getContent()))
        //         .build();
        // String aiResult = chatModel.chat(chatRequest).aiMessage().text();

        // TODO 用户白名单
        // String aiResult = bookAssistant.extractFrom(reqVO.getContent());
        // msgHandlerService.handle(reqVO, aiResult);
        msgHandlerService.handle(reqVO);

        return WeChatTextMessageRespVO.builder()
                .toUserName(reqVO.getFromUserName())
                .fromUserName(reqVO.getToUserName())
                .createTime(System.currentTimeMillis() / 1000)
                .msgType("text")
                .content("🆗，我收到了！")
                .build();
    }

}