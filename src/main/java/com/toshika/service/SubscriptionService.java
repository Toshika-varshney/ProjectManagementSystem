package com.toshika.service;

import com.toshika.modal.PlanType;
import com.toshika.modal.Subscription;
import com.toshika.modal.User;

public interface SubscriptionService {
    Subscription createSubscription (User user);

    Subscription getUserSubscription(Long userId)throws Exception;

    Subscription updateSubscription(Long userId, PlanType planType);

    boolean isValid(Subscription subscription);
}
