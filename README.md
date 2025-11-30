# EventFlow - Async Notification Demo

This is a demo application showcasing **Event-Driven Architecture**, **Asynchronous Processing**, and **Design Patterns** using Spring Boot.

## Features

- **Event-Driven**: Decouples the notification submission from processing using Spring Events.
- **Asynchronous Processing**: Uses a background worker and an in-memory queue to process notifications without blocking the main thread.
- **Real-Time Updates**: Uses **Server-Sent Events (SSE)** to stream processing logs directly to the browser.
- **Design Patterns**:
  - **Factory Pattern**: Dynamically creates `EmailNotification` or `SmsNotification` objects.
  - **Observer Pattern**: Uses Spring's `ApplicationEventPublisher` and `@EventListener` to notify the system of new requests.
  - **Producer-Consumer**: Implements a queue-based worker to simulate decoupled processing.

## Architecture

1. **Controller**: Receives the HTTP POST request.
2. **Service**:
   - Uses `NotificationFactory` to create the specific notification object.
   - Publishes a `NotificationEvent`.
3. **Listener**: Listens for the event and pushes the notification into a `BlockingQueue`.
4. **Worker**: A separate thread continuously polls the queue and processes (sends) the notifications.
5. **SSE Service**: The Worker pushes status updates to `SseService`, which streams them to the connected frontend clients in real-time.

## Tech Stack

- **Backend**: Java 17, Spring Boot 3
- **Frontend**: HTML5, CSS3, Vanilla JS
- **Build Tool**: Maven

## How to Run

1. **Prerequisites**: Ensure you have Java 17+ and Maven installed.
2. **Build**:
   ```bash
   mvn clean install
   ```
3. **Run**:
   ```bash
   mvn spring-boot:run
   ```
4. **Access**:
   Open your browser and go to `http://localhost:8080`.

## Testing

1. Open the web interface at `http://localhost:8080`.
2. Select a notification type (Email or SMS).
3. Enter a recipient and message.
4. Click **Send Notification**.
5. Watch the **Activity Log** on the page. You will see real-time updates as the backend worker processes your request:
   - `Request submitted...`
   - `Processing EMAIL for...`
   - `Successfully sent EMAIL...`

## Project Structure

```
src/main/java/com/example/demo
├── controller      # REST Controller
├── event           # Event classes
├── factory         # Factory Pattern implementation
├── listener        # Event Listener (Observer)
├── model           # Domain models (Notification interface & impl)
├── service         # Business logic, Queue management & SSE
└── worker          # Async Worker (Consumer)
```
