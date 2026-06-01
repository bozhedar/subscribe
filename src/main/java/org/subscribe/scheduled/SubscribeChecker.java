package org.subscribe.scheduled;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.subscribe.dao.UserRepository;
import org.subscribe.entity.SubType;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscribeChecker {
    private final UserRepository userRepository;

    @Transactional
    @SchedulerLock(name = "expireSubscriptions", lockAtMostFor = "10m", lockAtLeastFor = "1m")
    @Scheduled(cron = "${scheduled.subscribe-checker}")
    public void run() {
        log.info("Starting to change expired paid subscription type...");
        int updatedCount = userRepository.expireSubscriptions(SubType.FREE);
        log.info("Updated users: {}", updatedCount);
    }
}
