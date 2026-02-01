package com.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ServerEndpoint("/chat")
public class ChatWebSocket {

    // username -> session
    private static Map<String, Session> users = new ConcurrentHashMap<>();

    @OnOpen
    public void onOpen(Session session) {

        String username = getUsername(session);
        users.put(username, session);

        System.out.println(username + " connected");
        sendToUser(username, "Connected as " + username);
    }

    @OnMessage
    public void onMessage(String message, Session session) {

        String fromUser = getUsername(session);

        // Expected format: toUser:message
        if (!message.contains(":")) {
            sendToUser(fromUser, "Invalid format. Use: user:message");
            return;
        }

        String[] parts = message.split(":", 2);
        String toUser = parts[0];
        String msg = parts[1];

        Session targetSession = users.get(toUser);

        if (targetSession != null && targetSession.isOpen()) {
            send(targetSession, "Private from " + fromUser + ": " + msg);
            sendToUser(fromUser, "Private to " + toUser + ": " + msg);
        } else {
            sendToUser(fromUser, "User " + toUser + " is offline");
        }
    }

    @OnClose
    public void onClose(Session session) {
        String username = getUsername(session);
        users.remove(username);
        System.out.println(username + " disconnected");
    }

    private String getUsername(Session session) {
        return session.getRequestParameterMap()
                      .get("user")
                      .get(0);
    }

    private void send(Session session, String message) {
        try {
            session.getBasicRemote().sendText(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendToUser(String username, String message) {
        Session session = users.get(username);
        if (session != null) {
            send(session, message);
        }
    }
}
