package com.newgen.customerPortal.service;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.entity.Notification;
import com.newgen.customerPortal.repository.NotificationRepository;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepo;

    public NotificationService(NotificationRepository notificationRepo) {
        this.notificationRepo = notificationRepo;
    }

    public List<Notification> getAllNotifications(String customerId) {
        return notificationRepo.findByCustomerId(customerId);
    }


}
