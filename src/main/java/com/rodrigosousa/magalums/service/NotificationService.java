package com.rodrigosousa.magalums.service;

import com.rodrigosousa.magalums.controller.dto.ScheduleNotificationDTO;
import com.rodrigosousa.magalums.entity.Notification;
import com.rodrigosousa.magalums.entity.Status;
import com.rodrigosousa.magalums.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void scheduleNotification(ScheduleNotificationDTO dto){
        notificationRepository.save(dto.toNotification());
    }

    public Optional<Notification> findById(Long id){
        return notificationRepository.findById(id);
    }

    public void cancelNotification(Long id){
        var notification = findById(id);

        if(notification.isPresent()){
            notification.get().setStatus(Status.Values.CANCELED.toStatus());
            notificationRepository.save(notification.get());
        }
    }
}
