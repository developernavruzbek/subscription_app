package com.example.subseription.entity;

import com.example.subseription.entity.enums.SubscriptionStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import org.springframework.context.annotation.Profile;

@Entity
@Data
public class Subscription extends AbsEntity{
    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne()
    @JoinColumn(name = "chef_id")
    private User chef;

    private SubscriptionStatus status;

}
