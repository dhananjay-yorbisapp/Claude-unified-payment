package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Lookup.TransactionLimit;

@Repository
public interface TransactionLimitRepository extends JpaRepository<TransactionLimit, Long> {
    List<TransactionLimit> findByCustomer(User customer);

    List<TransactionLimit> findByCompany(Company company);

    Optional<TransactionLimit> findByCustomerAndLimitTypeAndCurrencyCode(
            User customer, String limitType, String currencyCode);
}
