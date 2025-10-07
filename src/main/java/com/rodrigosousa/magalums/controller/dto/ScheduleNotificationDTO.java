package com.rodrigosousa.magalums.controller.dto;

import com.rodrigosousa.magalums.entity.Channel;
import com.rodrigosousa.magalums.entity.Notification;
import com.rodrigosousa.magalums.entity.Status;

import java.time.LocalDateTime;

public record ScheduleNotificationDTO(LocalDateTime dateTime,
                                      String destination,
                                      String message,
                                      Channel.Values channel) {

    public Notification toNotification() {
        return new Notification(
                this.dateTime,
                this.destination,
                this.message,
                channel.toChannel(),
                Status.Values.PENDING.toStatus()
        );
    }
}
