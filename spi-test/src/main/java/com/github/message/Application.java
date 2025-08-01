package com.github.message;

public class Application {
    public static void main(String[] args) {
        MessageManager.sendSmartMessage("123@qq.com", "你好");

        MessageManager.sendSmartMessage("13479814595", "你好");

        MessageManager.sendSmartMessage("zhangsan", "你好");
    }
}
