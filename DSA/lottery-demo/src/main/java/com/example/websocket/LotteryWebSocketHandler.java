package com.example.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@Component
public class LotteryWebSocketHandler implements WebSocketHandler {

    private static final CopyOnWriteArrayList<WebSocketSession> sessions = new CopyOnWriteArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        log.info("新的WebSocket连接建立: {}", session.getId());
    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        // 处理客户端消息
        String payload = message.getPayload().toString();
        log.info("收到消息: {}", payload);
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误: {}", exception.getMessage());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        sessions.remove(session);
        log.info("WebSocket连接关闭: {}", session.getId());
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    // 广播新参与者消息
    public void broadcastNewParticipant(String participantName) {
        String message = String.format("{\"type\":\"new_participant\",\"name\":\"%s\"}", participantName);
        broadcastMessage(message);
    }

    // 广播抽奖结果
    public void broadcastLotteryResult(String winnerName) {
        String message = String.format("{\"type\":\"lottery_result\",\"winner\":\"%s\"}", winnerName);
        broadcastMessage(message);
    }

    private void broadcastMessage(String message) {
        for (WebSocketSession session : sessions) {
            if (session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(message));
                } catch (IOException e) {
                    log.error("发送WebSocket消息失败: {}", e.getMessage());
                }
            }
        }
    }

    public int getConnectedCount() {
        return sessions.size();
    }
}