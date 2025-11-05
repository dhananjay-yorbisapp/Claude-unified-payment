package com.yorbisapp.repository.Logging_Audit;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Logging_Audit.WalletAudit;
import com.yorbisapp.entity.Transaction_Payments.Transaction;
import com.yorbisapp.entity.Wallet_AccountManagement.Wallet;

@Repository
public interface WalletAuditRepository extends JpaRepository<WalletAudit, Long> {
    List<WalletAudit> findByWallet(Wallet wallet);

    List<WalletAudit> findByTransaction(Transaction transaction);

    @Query("SELECT wa FROM WalletAudit wa WHERE wa.wallet.walletId = :walletId ORDER BY wa.changedAt DESC")
    List<WalletAudit> findAuditHistoryByWalletId(@Param("walletId") Long walletId);
}
