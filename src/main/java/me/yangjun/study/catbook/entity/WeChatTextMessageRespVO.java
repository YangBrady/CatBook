package me.yangjun.study.catbook.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
// @JacksonXmlRootElement(localName = "xml")
public class WeChatTextMessageRespVO extends WeChatBaseMessageVO {
    @JacksonXmlProperty(localName = "Content")
    private String content;
}
