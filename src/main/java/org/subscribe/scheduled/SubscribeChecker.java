package org.subscribe.scheduled;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.subscribe.dao.UserRepository;
import org.subscribe.entity.SubType;
import org.subscribe.kafka.SubscribeEvent;
import org.subscribe.kafka.SubscribeEventProducer;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscribeChecker {
    private final UserRepository userRepository;
    private final SubscribeEventProducer subscribeEventProducer;
    private final SubscribeChecker transactionalSubscribeChecker;

    @SchedulerLock(name = "expireSubscriptions", lockAtMostFor = "10m", lockAtLeastFor = "1m")
    @Scheduled(cron = "${scheduled.subscribe-checker}")
    public void run() {

        List<String> updatedLogins = transactionalSubscribeChecker.expireSubscriptionsAndGetLogins();

        for (String login : updatedLogins) {
            subscribeEventProducer.sendExpiredEvent(new SubscribeEvent(login));
        }
    }

    @Transactional
    public List<String> expireSubscriptionsAndGetLogins() {
        log.info("Starting to change expired paid subscription type...");
        return userRepository.expireSubscriptionsAndGetLogins(SubType.FREE.name());
    }

}
