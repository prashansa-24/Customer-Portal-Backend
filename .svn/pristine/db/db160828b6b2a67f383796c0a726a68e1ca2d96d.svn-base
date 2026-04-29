package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.NotificationService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/notification/{customerId}")
    private ResponseData<?> getNotification(@PathVariable String customerId) {
        return new ResponseData<>(200, "Notification fetched successfully",
                notificationService.getAllNotifications(customerId));
    }

}
