package com.example.demo.controller;

import com.example.demo.service.NotificationService;
import com.example.demo.service.SseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

  private final NotificationService notificationService;
  private final SseService sseService;

  @Autowired
  public NotificationController(NotificationService notificationService, SseService sseService) {
    this.notificationService = notificationService;
    this.sseService = sseService;
  }

  @GetMapping("/stream")
  public SseEmitter streamLogs() {
    return sseService.addEmitter();
  }

  @PostMapping
  public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
    notificationService.submitNotification(request.getType(), request.getRecipient(), request.getMessage());
    return ResponseEntity.ok("Notification submitted successfully!");
  }

  public static class NotificationRequest {
    private String type;
    private String recipient;
    private String message;

    public String getType() {
      return type;
    }

    public void setType(String type) {
      this.type = type;
    }

    public String getRecipient() {
      return recipient;
    }

    public void setRecipient(String recipient) {
      this.recipient = recipient;
    }

    public String getMessage() {
      return message;
    }

    public void setMessage(String message) {
      this.message = message;
    }
  }
}
