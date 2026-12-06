package com.example.mssmartqueue.dto.response;

import com.example.mssmartqueue.enums.QueueStatus;

import java.time.LocalDateTime;

public record QueueItemResponse(
        Long id,
        String name,
        QueueStatus status,
        LocalDateTime createdAt
) {}
