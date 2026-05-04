package com.example.notify.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.notify.entity.Notification;
import com.example.notify.enums.Status;
import com.example.notify.enums.Type;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
                                                          // ↑ Long is the ID type
                                                          // findById() comes free from here
    List<Notification> findByUserId(Long userId);

    List<Notification> findByStatus(Status status);

    List<Notification> findByType(Type type);
}