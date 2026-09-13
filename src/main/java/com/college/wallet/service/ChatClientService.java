package com.college.wallet.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ChatClientService {
    private final ChatClient.Builder chatBuilder;
    public String ask(String question){
        return chatBuilder.build().prompt().user(question).functions("getBalance").call().content();
    }
}
