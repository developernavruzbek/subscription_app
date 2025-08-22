package com.example.subseription.service;

import com.example.subseription.dto.SubscriptionAddDTO;
import com.example.subseription.message.ResponseMessage;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@Service
public interface SubscriptionService {

   ResponseMessage getAllSubscriptions(HttpSession session);

   ResponseMessage createSubscription(SubscriptionAddDTO subscriptionAddDTO, HttpSession session);

   ResponseMessage deleteSubscription(HttpSession session,Long subscriptionId);

   ResponseMessage cancelSubscription(HttpSession session,Long subscriptionId);

}
