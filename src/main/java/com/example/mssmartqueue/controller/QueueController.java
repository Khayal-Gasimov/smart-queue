package com.example.mssmartqueue.controller;


import com.example.mssmartqueue.dto.request.CreateQueueRequest;
import com.example.mssmartqueue.dto.response.QueueItemResponse;
import com.example.mssmartqueue.dto.response.QueuePositionResponse;
import com.example.mssmartqueue.service.QueueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/queue")
@RequiredArgsConstructor
@Tag(name = "Queue Management", description = "Customer queue management endpoints")
public class QueueController {

    private final QueueService queueService;

    @PostMapping
    @Operation(summary = "Add a new customer to the queue")
    public ResponseEntity<QueueItemResponse> joinQueue(@Valid @RequestBody CreateQueueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(queueService.addCustomer(request));
    }

    @GetMapping
    @Operation(summary = "Get all waiting (WAITING) customers")
    public ResponseEntity<List<QueueItemResponse>> getWaitingList() {
        return ResponseEntity.ok(queueService.getWaitingQueue());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer status and queue position")
    public ResponseEntity<QueuePositionResponse> getCustomerPosition(@PathVariable Long id) {
        return ResponseEntity.ok(queueService.getCustomerPosition(id));
    }

    @PostMapping("/next")
    @Operation(summary = "Call the next customer in the queue (set status to SERVING)")
    public ResponseEntity<QueueItemResponse> callNext() {
        return ResponseEntity.ok(queueService.callNextCustomer());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove a customer from the queue")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        queueService.removeCustomer(id);
        return ResponseEntity.noContent().build();
    }
}