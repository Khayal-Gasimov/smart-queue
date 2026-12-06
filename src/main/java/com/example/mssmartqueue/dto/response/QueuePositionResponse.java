package com.example.mssmartqueue.dto.response;

import com.example.mssmartqueue.enums.QueueStatus;

import java.time.LocalDateTime;

public record QueuePositionResponse(
        Long id,
        String name,
        QueueStatus status,
        LocalDateTime createdAt,
        Integer position,
        String message
) {}
