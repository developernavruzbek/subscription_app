package com.example.subseription.controller.impl;

import com.example.subseription.controller.SubscriptionController;
import com.example.subseription.dto.SubscriptionAddDTO;
import com.example.subseription.message.ResponseMessage;
import com.example.subseription.repository.SubscriptionRepository;
import com.example.subseription.service.SubscriptionService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SubscriptionControllerImpl implements SubscriptionController {
    private final SubscriptionService subscriptionService;
    @Override
    public ResponseEntity<?> getAllSubscriptions(HttpSession session) {
        ResponseMessage responseMessage = subscriptionService.getAllSubscriptions(session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> createSubscription(SubscriptionAddDTO subscriptionAddDTO ,HttpSession session) {
        ResponseMessage responseMessage = subscriptionService.createSubscription(subscriptionAddDTO,session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> deleteSubscription(HttpSession session, Long subscriptionId) {
        ResponseMessage responseMessage = subscriptionService.deleteSubscription(session, subscriptionId);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> cancelSubscription(HttpSession session, Long subscriptionId) {
        ResponseMessage responseMessage = subscriptionService.cancelSubscription(session, subscriptionId);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
