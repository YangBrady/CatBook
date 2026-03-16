package me.yangjun.study.catbook.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
// @JacksonXmlRootElement(localName = "xml")
public class WeChatVoiceMessageVO extends WeChatBaseMessageVO {
    @JacksonXmlProperty(localName = "MediaId")
    private String mediaId;

    @JacksonXmlProperty(localName = "Format")
    private String format;

    @JacksonXmlProperty(localName = "MsgId")
    private long msgId;

    @JacksonXmlProperty(localName = "MsgDataId")
    private String msgDataId;

    @JacksonXmlProperty(localName = "Idx")
    private String idx;

    @JacksonXmlProperty(localName = "MediaId16K")
    private String mediaId16K;
}
