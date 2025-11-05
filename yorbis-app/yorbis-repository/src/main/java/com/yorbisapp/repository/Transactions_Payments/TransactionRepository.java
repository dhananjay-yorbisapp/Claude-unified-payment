package com.yorbisapp.repository.Transactions_Payments;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Transaction_Payments.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    Optional<Transaction> findByTransactionGuid(String transactionGuid);

    Optional<Transaction> findByTransactionReference(String transactionReference);

    List<Transaction> findByCustomer(User customer);

    List<Transaction> findByCompany(Company company);

    List<Transaction> findByStatus(Transaction.TransactionStatus status);

    Page<Transaction> findByCustomerAndInitiatedAtBetween(User customer, LocalDateTime start, LocalDateTime end,
            Pageable pageable);

    @Query("SELECT t FROM Transaction t WHERE t.customer.userId = :customerId AND t.status = :status ORDER BY t.initiatedAt DESC")
    List<Transaction> findByCustomerIdAndStatus(@Param("customerId") Long customerId,
            @Param("status") Transaction.TransactionStatus status);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.customer.userId = :customerId AND t.status = 'SUCCESS' AND t.initiatedAt BETWEEN :start AND :end")
    Double getTotalAmountByCustomerAndDateRange(@Param("customerId") Long customerId,
            @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
