package com.dyattakorah.phoneauth.service;

public interface SmsSender {
    void sendMessage(String recipient, String message);
}
