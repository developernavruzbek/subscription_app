package com.example.subseription.dto;

import com.example.subseription.entity.enums.SubscriptionStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class SubscriptionAddDTO {
    private Long userId;
    private Long chefId;
    @Enumerated(EnumType.STRING)
    private SubscriptionStatus subscriptionStatus;

}
