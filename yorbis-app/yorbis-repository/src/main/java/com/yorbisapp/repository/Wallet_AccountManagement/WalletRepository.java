package com.yorbisapp.repository.Wallet_AccountManagement;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Wallet_AccountManagement.Wallet;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByWalletGuid(String walletGuid);

    List<Wallet> findByCustomer(User customer);

    List<Wallet> findByCompany(Company company);

    Optional<Wallet> findByCustomerAndCurrencyCode(User customer, String currencyCode);

    List<Wallet> findByCustomerAndStatus(User customer, Wallet.WalletStatus status);

    @Query("SELECT w FROM Wallet w WHERE w.customer.userId = :customerId AND w.status = 'ACTIVE'")
    List<Wallet> findActiveWalletsByCustomerId(@Param("customerId") Long customerId);

    @Query("SELECT SUM(w.balance) FROM Wallet w WHERE w.customer.userId = :customerId AND w.currencyCode = :currency")
    Double getTotalBalanceByCustomerAndCurrency(@Param("customerId") Long customerId,
            @Param("currency") String currency);
}
