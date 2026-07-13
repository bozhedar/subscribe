package org.subscribe.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.subscribe.controller.dto.SubResponse;
import org.subscribe.service.SubscribeService;

@Controller
@RequestMapping("api/v1/subscribe")
@RequiredArgsConstructor
public class SubscribeController {
    private final SubscribeService subscribeService;

    @GetMapping
    public SubResponse getSubscribe(@RequestHeader("X-User-Login") String login) {
        return subscribeService.getSubscribe(login);
    }
}
