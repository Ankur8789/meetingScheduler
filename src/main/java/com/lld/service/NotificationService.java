package com.lld.service;

import java.util.List;

import com.lld.models.User;

public interface NotificationService {
    public void notify(List<User> user);
}
