package com.example.controller;

import com.example.service.LotteryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@Controller
public class LotteryController {

    @Autowired
    private LotteryService lotteryService;

    // 显示报名页面
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("participantCount", lotteryService.getParticipantCount());
        return "index";
    }

    // 显示大屏幕页面
    @GetMapping("/screen")
    public String screen(Model model) {
        model.addAttribute("participants", lotteryService.getAllParticipants());
        return "screen";
    }
}