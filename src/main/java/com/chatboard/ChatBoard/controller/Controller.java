package com.chatboard.ChatBoard.controller;

import com.chatboard.ChatBoard.model.ChatMessage;
import com.chatboard.ChatBoard.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.GetMapping;


@org.springframework.stereotype.Controller
public class Controller {

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public  ChatMessage SendMessage(ChatMessage messages){
        return messages;
    }

    @GetMapping("chat")
    public String chat(){
        return "chat";
    }

}
