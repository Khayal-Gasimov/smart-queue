package com.example.mssmartqueue.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateQueueRequest(
        @NotBlank(message = "Customer name cannot be blank")
        @Size(max = 150, message = "Customer name can be at most 150 characters")
        String name
) {}