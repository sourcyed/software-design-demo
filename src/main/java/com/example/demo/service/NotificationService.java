package com.example.demo.service;

import com.example.demo.event.NotificationEvent;
import com.example.demo.factory.NotificationFactory;
import com.example.demo.model.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

  private final NotificationFactory notificationFactory;
  private final ApplicationEventPublisher eventPublisher;

  @Autowired
  public NotificationService(NotificationFactory notificationFactory, ApplicationEventPublisher eventPublisher) {
    this.notificationFactory = notificationFactory;
    this.eventPublisher = eventPublisher;
  }

  public void submitNotification(String type, String recipient, String message) {
    // Create Notification using Factory Pattern
    Notification notification = notificationFactory.createNotification(type, recipient, message);

    // Publish Event (Observer Pattern)
    // The listener will pick this up and put it in the queue.
    eventPublisher.publishEvent(new NotificationEvent(this, notification));
  }
}
