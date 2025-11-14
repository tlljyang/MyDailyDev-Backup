package com.example;

import com.example.entity.Participant;
import com.example.repository.ParticipantRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@SpringBootApplication
public class LotteryDemoApplication implements CommandLineRunner {

    @Autowired
    private ParticipantRepository participantRepository;

    public static void main(String[] args) {
        SpringApplication.run(LotteryDemoApplication.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) {
        // 清理无效数据
        List<Participant> invalidParticipants = participantRepository.findAll()
                .stream()
                .filter(p -> p.getName() == null || p.getName().isEmpty())
                .collect(Collectors.toList());

        if (!invalidParticipants.isEmpty()) {
            log.warn("发现 {} 条无效参与者记录，正在清理...", invalidParticipants.size());
            participantRepository.deleteAll(invalidParticipants);
            log.info("已清理 {} 条无效记录", invalidParticipants.size());
        }

        // 检查数据库连接
        long count = participantRepository.count();
        log.info("当前数据库中的有效参与者数量: {}", count);
    }
}