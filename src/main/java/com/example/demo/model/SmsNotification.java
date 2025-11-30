package com.example.demo.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SmsNotification implements Notification {
  private static final Logger log = LoggerFactory.getLogger(SmsNotification.class);

  private String recipient;
  private String message;

  public SmsNotification(String recipient, String message) {
    this.recipient = recipient;
    this.message = message;
  }

  @Override
  public String getType() {
    return "SMS";
  }

  @Override
  public String getRecipient() {
    return recipient;
  }

  @Override
  public String getMessage() {
    return message;
  }

  @Override
  public void send() {
    log.info("Sending SMS to {}: {}", recipient, message);
    // Simulate network delay
    try {
      Thread.sleep(300);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    log.info("SMS sent successfully.");
  }
}
