package com.github.message;

/**
 * SPI 接口：消息提供者，提供者实现类需要实现此接口
 */
public interface MessageProvider {

    /**
     * 发送消息
     *
     * @param to      接收者
     * @param message 消息内容
     */
    void sendMessage(String to, String message);

    /**
     * 检查是否支持指定的消息
     *
     * @param to 接收者（邮箱、手机号、微信号）
     * @return 是否支持
     */
    Boolean supports(String to);

}
