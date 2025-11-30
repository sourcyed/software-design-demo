package com.example.demo.factory;

import com.example.demo.model.EmailNotification;
import com.example.demo.model.Notification;
import com.example.demo.model.SmsNotification;
import org.springframework.stereotype.Component;

@Component
public class NotificationFactory {

  public Notification createNotification(String type, String recipient, String message) {
    if (type == null) {
      return null;
    }
    if (type.equalsIgnoreCase("EMAIL")) {
      return new EmailNotification(recipient, message);
    } else if (type.equalsIgnoreCase("SMS")) {
      return new SmsNotification(recipient, message);
    }
    throw new IllegalArgumentException("Unknown notification type: " + type);
  }
}
