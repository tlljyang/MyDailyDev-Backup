package com.example.controller;

import com.example.entity.Participant;
import com.example.service.LotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class WebSocketController {

    @Autowired
    private LotteryService lotteryService;

    @MessageMapping("/requestParticipants")
    @SendTo("/topic/participants")
    public List<Participant> sendParticipants() {
        return lotteryService.getAllParticipants();
    }
}