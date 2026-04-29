package com.newgen.customerPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.newgen.customerPortal.entity.Notification;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, String> {
    List<Notification> findByCustomerId(String customerId);

}
