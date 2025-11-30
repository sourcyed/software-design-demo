package com.example.demo.listener;

import com.example.demo.event.NotificationEvent;
import com.example.demo.service.NotificationQueueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class NotificationEventListener {

  private static final Logger log = LoggerFactory.getLogger(NotificationEventListener.class);
  private final NotificationQueueService queueService;

  @Autowired
  public NotificationEventListener(NotificationQueueService queueService) {
    this.queueService = queueService;
  }

  @EventListener
  @Async
  public void handleNotificationEvent(NotificationEvent event) {
    log.info("🔔 Event received: {}", event.getNotification().getType());
    queueService.addToQueue(event.getNotification());
  }
}
