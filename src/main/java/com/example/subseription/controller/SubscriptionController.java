package com.example.subseription.controller;

import com.example.subseription.dto.SubscriptionAddDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/subscription")
public interface SubscriptionController{

    @GetMapping("/all-subscriptions")
    ResponseEntity<?> getAllSubscriptions(HttpSession session);

    @PostMapping("/create-subscription")
    ResponseEntity<?> createSubscription(@RequestBody SubscriptionAddDTO subscriptionAddDTO,HttpSession session);

    @DeleteMapping("/delete-subscription")
    ResponseEntity<?> deleteSubscription(HttpSession session,@RequestParam Long subscriptionId);

    @PutMapping("/cancel-subscription")
    ResponseEntity<?> cancelSubscription(HttpSession session,@RequestParam Long subscriptionId);


}
