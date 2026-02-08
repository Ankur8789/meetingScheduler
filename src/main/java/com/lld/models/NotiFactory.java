package com.lld.models;

import java.util.HashMap;

import com.lld.service.NotificationService;
import com.lld.service.impl.BookedNotification;

public class NotiFactory {
    private final HashMap<NotificationTypes, NotificationService> services;

    public NotiFactory() {
        this.services = new HashMap<>();
        this.services.put(NotificationTypes.BOOKED, new BookedNotification());
        this.services.put(NotificationTypes.CANCELLED, new BookedNotification());
    }

    public NotificationService getService(NotificationTypes type) {
        return this.services.get(type);
    }
}
