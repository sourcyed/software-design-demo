package com.example.demo.service;

import com.example.demo.model.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class NotificationQueueService {

  private static final Logger log = LoggerFactory.getLogger(NotificationQueueService.class);
  private final BlockingQueue<Notification> queue = new LinkedBlockingQueue<>();

  public void addToQueue(Notification notification) {
    try {
      queue.put(notification);
      log.info("Added to processing queue: [{}] for {}", notification.getType(), notification.getRecipient());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      log.error("Failed to add to queue", e);
    }
  }

  public Notification takeFromQueue() throws InterruptedException {
    return queue.take();
  }
}
