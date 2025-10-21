package edu.anant.WebSocket_Demp.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/sendMessage") // client -> /app/sendMessage
    @SendTo("/topic/public") // Server -> /topic/public
    public String sendMessage(@Payload String message){
         return  message;
    }
}