package com.example.mssmartqueue.service;

import com.example.mssmartqueue.dto.request.CreateQueueRequest;
import com.example.mssmartqueue.dto.response.QueueItemResponse;
import com.example.mssmartqueue.dto.response.QueuePositionResponse;

import java.util.List;

public interface QueueService {
    QueueItemResponse addCustomer(CreateQueueRequest request);
    List<QueueItemResponse> getWaitingQueue();
    QueuePositionResponse getCustomerPosition(Long id);
    QueueItemResponse callNextCustomer();
    void removeCustomer(Long id);
}
