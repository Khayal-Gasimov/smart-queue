package com.example.mssmartqueue.repository;

import com.example.mssmartqueue.entity.QueueItem;
import com.example.mssmartqueue.enums.QueueStatus;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static jakarta.persistence.LockModeType.PESSIMISTIC_WRITE;

public interface QueueRepository extends JpaRepository<QueueItem, Long> {

    List<QueueItem> findAllByStatusOrderByCreatedAtAscIdAsc(QueueStatus status);

    @Lock(PESSIMISTIC_WRITE)
    @QueryHints({@QueryHint(name = "jakarta.persistence.lock.timeout", value = "3000")})
    Optional<QueueItem> findFirstByStatusOrderByCreatedAtAscIdAsc(QueueStatus status);

    @Query("""
        SELECT COUNT(q) FROM QueueItem q
        WHERE q.status = 'WAITING'
          AND (q.createdAt < :createdAt OR (q.createdAt = :createdAt AND q.id < :id))
    """)
    long countAheadInQueue(@Param("createdAt") LocalDateTime createdAt, @Param("id") Long id);
}
