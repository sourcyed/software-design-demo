package com.example.demo.worker;

import com.example.demo.model.Notification;
import com.example.demo.service.NotificationQueueService;
import com.example.demo.service.SseService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationWorker {

  private static final Logger log = LoggerFactory.getLogger(NotificationWorker.class);
  private final NotificationQueueService queueService;
  private final SseService sseService;

  @Autowired
  public NotificationWorker(NotificationQueueService queueService, SseService sseService) {
    this.queueService = queueService;
    this.sseService = sseService;
  }

  @PostConstruct
  public void startWorker() {
    new Thread(() -> {
      log.info("Notification Worker started...");
      while (true) {
        try {
          Notification notification = queueService.takeFromQueue();
          processNotification(notification);
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    }).start();
  }

  private void processNotification(Notification notification) {
    String startMsg = "Processing " + notification.getType() + " for " + notification.getRecipient();
    log.info(startMsg);
    sseService.sendLog(startMsg);

    notification.send();

    String endMsg = "Successfully sent " + notification.getType() + " to " + notification.getRecipient();
    sseService.sendLog(endMsg);
  }
}
