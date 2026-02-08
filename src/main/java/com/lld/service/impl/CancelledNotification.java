package com.lld.service.impl;

import java.util.List;

import com.lld.models.User;
import com.lld.service.NotificationService;

public class CancelledNotification implements NotificationService {

    @Override
    public void notify(List<User> user) {
        for (User u : user) {
            // send Email to u
            System.out.println("Hi " + u.getName() + "Meeting could not be booked due to room unavilabilty");
        }
    }

}
