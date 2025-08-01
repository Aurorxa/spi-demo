package com.github.message;

import com.google.auto.service.AutoService;

@AutoService(MessageProvider.class)
public class EmailMessageProvider implements MessageProvider {
    @Override
    public void sendMessage(String to, String message) {
        System.out.println();
        System.out.println("====== 发送邮件开始 ======");
        System.out.println("接收者：" + to);
        System.out.println("消息内容：" + message);
        System.out.println("====== 发送邮件结束 ======");
    }

    @Override
    public Boolean supports(String to) {
        // 判断消息是否支持邮箱
        return to.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }
}
