package com.example.subseription.dto;

import com.example.subseription.entity.enums.SubscriptionStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class SubscriptionShowDTO {
    private Long id;
    private String username;
    private String chefName;
    @Enumerated(EnumType.STRING)
    private SubscriptionStatus subscriptionStatus;
}
