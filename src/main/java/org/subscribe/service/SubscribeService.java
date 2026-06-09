package org.subscribe.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.subscribe.controller.dto.SubResponse;
import org.subscribe.dao.UserRepository;
import org.subscribe.entity.UserEntity;

@Service
@RequiredArgsConstructor
public class SubscribeService {
    private final UserRepository userRepository;

    public SubResponse getSubscribe(String login) {
        UserEntity user = userRepository
                .findByKeycloakLogin(login)
                .orElseThrow(EntityNotFoundException::new);

        return new SubResponse(
                user.getSubType().isPaid()
        );
    }
}
