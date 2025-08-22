package com.example.subseription.service.impl;

import com.example.subseription.dto.RecipeShowDTO;
import com.example.subseription.dto.SubscriptionAddDTO;
import com.example.subseription.dto.SubscriptionShowDTO;
import com.example.subseription.entity.Recipe;
import com.example.subseription.entity.Subscription;
import com.example.subseription.entity.User;
import com.example.subseription.entity.enums.Role;
import com.example.subseription.entity.enums.SubscriptionStatus;
import com.example.subseription.message.ResponseMessage;
import com.example.subseription.repository.SubscriptionRepository;
import com.example.subseription.repository.UserRepository;
import com.example.subseription.service.SubscriptionService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    private SubscriptionShowDTO mapToShowDTO(Subscription subscription) {
        SubscriptionShowDTO dto = new SubscriptionShowDTO();
        dto.setId(subscription.getId());
        dto.setUsername(subscription.getUser().getUsername());
        dto.setChefName(subscription.getChef().getUsername());
        dto.setSubscriptionStatus(subscription.getStatus());
        return dto;
    }


    @Override
    public ResponseMessage getAllSubscriptions(HttpSession session) {
        List<Subscription> all = subscriptionRepository.findAll();

        List<SubscriptionShowDTO> showAllSubscriptions = all.stream()
                .map(this::mapToShowDTO)
                .collect(Collectors.toList());

        if (showAllSubscriptions.isEmpty()) {
            return  ResponseMessage.builder().success(false).message("Subscriptions not yet available").data(null).build();
        }
        return ResponseMessage.builder().success(true).message("All subscriptions: ").data(showAllSubscriptions).build();
    }

    @Override
    public ResponseMessage createSubscription(SubscriptionAddDTO subscriptionAddDTO, HttpSession session) {
        Subscription subscription = new Subscription();

        Optional<User> byUserId = userRepository.findById(subscriptionAddDTO.getUserId());
        Optional<User> byChefId = userRepository.findById(subscriptionAddDTO.getChefId());

        if(byUserId.isEmpty() || Objects.equals(byUserId.get().getRole(), Role.CHEF)){
            return  ResponseMessage.builder().success(false).message("User not found").data(null).build();
        }
        if(byChefId.isEmpty() || Objects.equals(byChefId.get().getRole(), Role.USER)){
            return  ResponseMessage.builder().success(false).message("Chef not found").data(null).build();
        }

        subscription.setUser(byUserId.get());
        subscription.setChef(byChefId.get());
        subscription.setStatus(subscriptionAddDTO.getSubscriptionStatus());
        subscriptionRepository.save(subscription);

        return  ResponseMessage.builder().success(true).message("Subscription created").data(mapToShowDTO(subscription)).build();

    }

    @Override
    public ResponseMessage deleteSubscription(HttpSession session, Long subscriptionId) {
        Optional<Subscription> subscription = subscriptionRepository.findById(subscriptionId);
        if(subscription.isEmpty()){
            return  ResponseMessage.builder().success(false).message("Subscription not found").data(null).build();
        }
        subscriptionRepository.deleteById(subscription.get().getId());
        return  ResponseMessage.builder().success(true).message("Subscription deleted").data(mapToShowDTO(subscription.get())).build();
    }

    @Override
    public ResponseMessage cancelSubscription(HttpSession session, Long subscriptionId) {
        User currentUser = (User) session.getAttribute("currentUser");
        if(currentUser == null){
            return  ResponseMessage.builder().success(false).message("Login in please").data(null).build();
        }
        Optional<Subscription> subscription = subscriptionRepository.findById(subscriptionId);
        if(subscription.isEmpty()){
            return  ResponseMessage.builder().success(false).message("Subscription not found").data(null).build();
        }

        if (!Objects.equals(subscription.get().getUser().getId(), currentUser.getId())){
            return  ResponseMessage.builder().success(false).message("You do not have the right to unsubscribe").data(null).build();
        }
        subscription.get().setStatus(SubscriptionStatus.CANCELLED);
        subscriptionRepository.save(subscription.get());
        return ResponseMessage.builder().success(true).message("Subscription cancelled").data(mapToShowDTO(subscription.get())).build();
    }
}
