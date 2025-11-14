package com.example.controller;

import com.example.entity.Participant;
import com.example.service.LotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private LotteryService lotteryService;

    @PostMapping("/participants")
    public ResponseEntity<Map<String, Object>> addParticipant(@RequestParam String name) {
        Map<String, Object> response = new HashMap<>();
        try {
            Participant participant = lotteryService.addParticipant(name);
            response.put("success", true);
            response.put("participant", participant);
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            // 捕获数据库唯一约束违反异常
            response.put("success", false);
            response.put("message", "不允许重复提交，每个人只能参与一次！");
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/reset")
    public ResponseEntity<Map<String, Object>> resetParticipants() {
        Map<String, Object> response = new HashMap<>();
        try {
            lotteryService.resetParticipants();
            response.put("success", true);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/draw")
    public ResponseEntity<Map<String, Object>> drawLottery() {
        Map<String, Object> response = new HashMap<>();
        try {
            String winner = lotteryService.drawLottery();
            response.put("success", true);
            response.put("winner", winner);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/participants")
    public ResponseEntity<Map<String, Object>> getParticipants() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("participants", lotteryService.getAllParticipants());
        response.put("count", lotteryService.getParticipantCount());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/participants/count")
    public ResponseEntity<Map<String, Object>> getParticipantCount() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", lotteryService.getParticipantCount());
        return ResponseEntity.ok(response);
    }
}