package com.example.mssmartqueue.service.impl;

import com.example.mssmartqueue.dto.request.CreateQueueRequest;
import com.example.mssmartqueue.dto.response.QueueItemResponse;
import com.example.mssmartqueue.dto.response.QueuePositionResponse;
import com.example.mssmartqueue.entity.QueueItem;
import com.example.mssmartqueue.enums.QueueStatus;
import com.example.mssmartqueue.exception.ResourceNotFoundException;
import com.example.mssmartqueue.mapper.QueueMapper;
import com.example.mssmartqueue.repository.QueueRepository;
import com.example.mssmartqueue.service.QueueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.example.mssmartqueue.enums.QueueStatus.WAITING;

@Slf4j
@Service
@RequiredArgsConstructor
public class QueueServiceImpl implements QueueService {

    private final QueueRepository queueRepository;
    private final QueueMapper queueMapper;

    @Override
    @Transactional
    public QueueItemResponse addCustomer(CreateQueueRequest request) {
        QueueItem item = QueueItem.builder()
                .name(request.name().trim())
                .status(WAITING)
                .build();

        QueueItem saved = queueRepository.save(item);
        log.info("New customer added to the queue: id={}, name={}", saved.getId(), saved.getName());
        return queueMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<QueueItemResponse> getWaitingQueue() {
        return queueRepository.findAllByStatusOrderByCreatedAtAscIdAsc(WAITING)
                .stream()
                .map(queueMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public QueuePositionResponse getCustomerPosition(Long id) {
        QueueItem item = queueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: ID = " + id));

        if (item.getStatus() != WAITING) {
            return new QueuePositionResponse(
                    item.getId(),
                    item.getName(),
                    item.getStatus(),
                    item.getCreatedAt(),
                    null,
                    "Customer is not currently in the waiting queue (Status: " + item.getStatus() + ")"
            );
        }

        long aheadCount = queueRepository.countAheadInQueue(item.getCreatedAt(), item.getId());
        int position = (int) aheadCount + 1;

        return new QueuePositionResponse(
                item.getId(),
                item.getName(),
                item.getStatus(),
                item.getCreatedAt(),
                position,
                "You are at position " + position + " in the queue"
        );
    }

    @Override
    @Transactional
    public QueueItemResponse callNextCustomer() {
        queueRepository.findFirstByStatusOrderByCreatedAtAscIdAsc(QueueStatus.SERVING)
                .ifPresent(current -> {
                    current.setStatus(QueueStatus.COMPLETED);
                    queueRepository.save(current);
                    log.info("Previous customer's service completed: id={}", current.getId());
                });

        QueueItem nextCustomer = queueRepository.findFirstByStatusOrderByCreatedAtAscIdAsc(WAITING)
                .orElseThrow(() -> new ResourceNotFoundException("No customers waiting in the queue"));

        nextCustomer.setStatus(QueueStatus.SERVING);
        QueueItem updated = queueRepository.save(nextCustomer);
        log.info("Next customer called: id={}, name={}", updated.getId(), updated.getName());
        return queueMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void removeCustomer(Long id) {
        if (!queueRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer to delete not found: ID = " + id);
        }
        queueRepository.deleteById(id);
        log.info("Customer removed from the queue: id={}", id);
    }
}