package com.example.service;

import com.example.entity.Participant;
import com.example.repository.ParticipantRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Slf4j
@Service
public class LotteryService {
    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    // 使用内存存储参与者信息
    private final List<Participant> participants = new CopyOnWriteArrayList<>();
    @Transactional
    public Participant addParticipant(String name) {
        Participant participant = new Participant();
        participant.setName(name);
        Participant saved = participantRepository.save(participant);

        // 添加到内存列表
        participants.add(saved);

        // 通过WebSocket广播新参与者 - 只发送姓名列表
        List<String> participantNames = participants.stream()
                .map(Participant::getName)
                .collect(Collectors.toList());
        messagingTemplate.convertAndSend("/topic/participants", participantNames);

        log.info("添加参与者: {}", name);
        return saved;
    }

    public List<Participant> getAllParticipants() {
        return participants;
    }

    public List<String> getAllParticipantNames() {
        return participants.stream()
                .map(Participant::getName)
                .collect(Collectors.toList());
    }

    public Long getParticipantCount() {
        return (long) participants.size();
    }

    @Transactional
    public String drawLottery() {
        if (participants.isEmpty()) {
            throw new RuntimeException("没有参与者，无法抽奖");
        }

        if (participants.size() < 2) {
            throw new RuntimeException("至少需要2名参与者");
        }

        // 随机选择获奖者
        int winnerIndex = new Random().nextInt(participants.size());
        Participant winner = participants.get(winnerIndex);

        // 广播抽奖结果
        messagingTemplate.convertAndSend("/topic/lotteryResult", winner.getName());

        log.info("抽奖结果: {}", winner.getName());
        return winner.getName();
    }

    @Transactional
    public void resetParticipants() {
        participantRepository.deleteAll();
        participants.clear();

        // 通过WebSocket广播重置
        messagingTemplate.convertAndSend("/topic/participants", new ArrayList<String>());

        log.info("参与者列表已重置");
    }

    // 初始化时从数据库加载参与者
    @PostConstruct
    public void init() {
        participants.clear();
        participants.addAll(participantRepository.findAllByOrderByCreatedAtDesc());
        log.info("初始化参与者列表，数量: {}", participants.size());
    }
}