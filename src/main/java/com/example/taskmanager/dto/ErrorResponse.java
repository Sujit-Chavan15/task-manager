
package com.example.taskmanager.dto;

import java.time.LocalDateTime;
import java.util.List;


public class ErrorResponse {

    private List<String> messages;
    private int status;
    private LocalDateTime timestamp;

    public ErrorResponse(List<String> messages, int status, LocalDateTime timestamp) {
        this.messages = messages;
        this.status = status;
        this.timestamp = timestamp;
    }

    public List<String> getMessages() {
        return messages;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
