package me.yangjun.study.catbook.service;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(wiringMode = EXPLICIT, chatModel = "chatModel")
public interface BookAssistant {
    @UserMessage("从这段话中提取需要记录的账务信息，包括时间、分类、金额、用户等：{{text}}")
    String extractFrom(@V("text") String text);
}
