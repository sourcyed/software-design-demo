package com.example.demo.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailNotification implements Notification {
  private static final Logger log = LoggerFactory.getLogger(EmailNotification.class);

  private String recipient;
  private String message;

  public EmailNotification(String recipient, String message) {
    this.recipient = recipient;
    this.message = message;
  }

  @Override
  public String getType() {
    return "EMAIL";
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
    log.info("Sending EMAIL to {}: {}", recipient, message);
    // Simulate network delay
    try {
      Thread.sleep(500);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    log.info("EMAIL sent successfully.");
  }
}
