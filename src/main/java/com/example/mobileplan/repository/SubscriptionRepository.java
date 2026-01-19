package com.example.mobileplan.repository;

import com.example.mobileplan.entity.Subscription;
import com.example.mobileplan.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findByUserAndStatus(User user, String status);
}
