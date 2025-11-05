package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Lookup.WebhookEvent;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;


@Repository
public interface WebhookEventRepository extends JpaRepository<WebhookEvent, Long> {
    Optional<WebhookEvent> findByEventGuid(String eventGuid);

    List<WebhookEvent> findByProvider(PaymentProvider provider);

    List<WebhookEvent> findByProcessingStatus(WebhookEvent.ProcessingStatus status);

    @Query("SELECT we FROM WebhookEvent we WHERE we.processingStatus = 'PENDING' ORDER BY we.receivedAt ASC")
    List<WebhookEvent> findPendingEvents();
}
