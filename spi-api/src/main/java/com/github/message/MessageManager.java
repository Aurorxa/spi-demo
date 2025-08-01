package com.github.message;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ServiceLoader;

/**
 * 消息管理器，获取所有消息提供者，并调用提供者的方法
 */
public class MessageManager {

    private static final List<MessageProvider> messageProviderList = new ArrayList<>();

    private static final boolean DEBUG_ENABLED = Boolean.parseBoolean(
            System.getProperty("message.debug", "false")
    );

    static {
        ServiceLoader<MessageProvider> loader = ServiceLoader.load(MessageProvider.class);
        loader.forEach(messageProviderList::add);
        // 打印日志信息
        if (DEBUG_ENABLED) {
            System.out.println("✅ 共加载 " + messageProviderList.size() + " 个消息服务提供者");
            for (MessageProvider messageProvider : messageProviderList) {
                System.out.println("🔍 发现 SPI 服务 --> " + messageProvider
                        .getClass()
                        .getName());
            }
        }
    }

    /**
     * 根据接收者智能发送消息
     *
     * @param to      接收者
     * @param message 消息内容
     */
    public static void sendSmartMessage(String to, String message) {
        for (MessageProvider messageProvider : messageProviderList) {
            if (messageProvider.supports(to)) {
                messageProvider.sendMessage(to, message);
            }
        }
    }

    /**
     * 获取所有已注册的服务提供者（可用于监控或管理）
     */
    public static List<MessageProvider> getAllProviders() {
        return new ArrayList<>(messageProviderList);
    }

}
