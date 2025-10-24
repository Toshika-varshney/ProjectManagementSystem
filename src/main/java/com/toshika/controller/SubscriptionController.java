package com.toshika.controller;

import com.toshika.modal.PlanType;
import com.toshika.modal.Subscription;
import com.toshika.modal.User;
import com.toshika.service.SubscriptionService;
import com.toshika.service.UserService;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscription")
public class SubscriptionController  {

    @Autowired
    private SubscriptionService subscriptionService;

    @Autowired
    private UserService userService;

    public ResponseEntity<Subscription> getUserSubscription(
                                                            @RequestHeader("Authorization")String jwt
                                                           )throws Exception{
        User user=userService.findUserProfileByJwt(jwt);

        Subscription subscription=subscriptionService.getUserSubscription(user.getId());
        return new ResponseEntity<>(subscription, HttpStatus.OK);
    }

    @PatchMapping("/upgrade")

    public ResponseEntity<Subscription> upgradeSubscription(
            @RequestParam PlanType planType,
            @RequestHeader("Authorization")String jwt
    )throws Exception{
        User user=userService.findUserProfileByJwt(jwt);

        Subscription subscription=subscriptionService.updateSubscription(user.getId(),planType);
        return new ResponseEntity<>(subscription, HttpStatus.OK);
    }

}
