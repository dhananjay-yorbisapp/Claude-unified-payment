package com.yorbisapp.repository.Wallet_AccountManagement;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Wallet_AccountManagement.BankAccount;


@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    Optional<BankAccount> findByAccountGuid(String accountGuid);

    List<BankAccount> findByCustomer(User customer);

    List<BankAccount> findByCompany(Company company);

    List<BankAccount> findByCustomerAndStatus(User customer, BankAccount.AccountStatus status);

    Optional<BankAccount> findByCustomerAndIsPrimaryTrue(User customer);

    @Query("SELECT ba FROM BankAccount ba WHERE ba.customer.userId = :customerId AND ba.isVerified = true")
    List<BankAccount> findVerifiedAccountsByCustomerId(@Param("customerId") Long customerId);
}
