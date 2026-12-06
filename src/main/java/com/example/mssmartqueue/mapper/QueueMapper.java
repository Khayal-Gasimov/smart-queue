package com.example.mssmartqueue.mapper;

import com.example.mssmartqueue.dto.response.QueueItemResponse;
import com.example.mssmartqueue.entity.QueueItem;
import org.springframework.stereotype.Component;

@Component
public class QueueMapper {

    public QueueItemResponse toResponse(QueueItem item) {
        return new QueueItemResponse(
                item.getId(),
                item.getName(),
                item.getStatus(),
                item.getCreatedAt()
        );
    }
}
