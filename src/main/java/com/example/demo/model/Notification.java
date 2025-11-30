package com.example.demo.model;

public interface Notification {
  String getType();

  String getMessage();

  String getRecipient();

  void send(); // Simulation of sending
}
