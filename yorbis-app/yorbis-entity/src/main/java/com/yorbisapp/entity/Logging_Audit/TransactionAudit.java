package com.yorbisapp.entity.Logging_Audit;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Transaction_Payments.Transaction;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_transaction_audit")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionAudit implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transaction_id")
    private Transaction transaction;
    @Column(nullable = false)
    private String action;
    private String oldStatus;
    private String newStatus;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by")
    private User changedBy;
    @CreationTimestamp
    private LocalDateTime changedAt;
}
