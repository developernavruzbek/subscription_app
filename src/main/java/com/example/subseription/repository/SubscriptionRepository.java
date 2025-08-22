package com.example.subseription.repository;

import com.example.subseription.entity.Subscription;
import com.example.subseription.entity.enums.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {
    List<Subscription> findByUserIdAndStatus(Long userId, SubscriptionStatus status);
    List<Subscription> findAll();
    Optional<Subscription> findByUserIdAndChefId(Long userId, Long chefId);
}
