package com.yorbisapp.repository.Logging_Audit;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Logging_Audit.TransactionAudit;
import com.yorbisapp.entity.Transaction_Payments.Transaction;


@Repository
public interface TransactionAuditRepository extends JpaRepository<TransactionAudit, Long> {
    List<TransactionAudit> findByTransaction(Transaction transaction);

    @Query("SELECT ta FROM TransactionAudit ta WHERE ta.transaction.transactionId = :txnId ORDER BY ta.changedAt DESC")
    List<TransactionAudit> findAuditHistoryByTransactionId(@Param("txnId") Long txnId);
}
