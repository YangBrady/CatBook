package me.yangjun.study.catbook.service;

import lombok.extern.slf4j.Slf4j;
import me.yangjun.study.catbook.entity.WeChatTextMessageReqVO;
import me.yangjun.study.catbook.util.TimestampUtils;
import org.apache.commons.lang3.Strings;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

@Service
@Slf4j
public class MsgTextHandlerServiceImpl implements MsgHandlerService {
    private static final String FILE_PATH = "D:\\tmp\\catBookData\\book.txt";

    @Override
    public void handle(WeChatTextMessageReqVO reqVO) {
        // 创建时间改成可读格式，上下文识别出支付时间、金额、用途，然后识别出分类
        // String creatTimestamp = TimestampUtils.convert(reqVO.getCreateTime());
        String creatTimestamp = TimestampUtils.current();

        String userName = "";
        if (Strings.CS.equals(reqVO.getFromUserName(), "orHIX6idudpv4zpbWrMNKWpoWi0c")) {
            userName = "Brady Yang";
        } else if (Strings.CS.equals(reqVO.getFromUserName(), "orHIX6ia_w-Z0B9-czg3wf4RBxkc")) {
            userName = "Juice Lv";
        }
        String msg = creatTimestamp + "," + userName + "," + reqVO.getContent();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            // 如果文件已有内容，则先写入换行符
            File file = new File(FILE_PATH);
            if (file.exists() && file.length() > 0) {
                writer.newLine();
            }
            writer.write(msg);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void handle(WeChatTextMessageReqVO reqVO, String aiResult) {
        // 创建时间改成可读格式，上下文识别出支付时间、金额、用途，然后识别出分类I
        String creatTimestamp = TimestampUtils.convert(reqVO.getCreateTime());

        String userName = "";
        if (Strings.CS.equals(reqVO.getFromUserName(), "orHIX6idudpv4zpbWrMNKWpoWi0c")) {
            userName = "Brady Yang";
        } else if (Strings.CS.equals(reqVO.getFromUserName(), "orHIX6ia_w-Z0B9-czg3wf4RBxkc")) {
            userName = "Juice Lv";
        }
        String msg = creatTimestamp + "," + userName + "," + reqVO.getContent() + "," + aiResult;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            // 如果文件已有内容，则先写入换行符
            File file = new File(FILE_PATH);
            if (file.exists() && file.length() > 0) {
                writer.newLine();
            }
            writer.write(msg);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
