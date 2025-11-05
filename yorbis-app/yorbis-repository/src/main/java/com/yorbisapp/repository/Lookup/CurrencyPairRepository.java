package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Lookup.CurrencyPair;


@Repository
public interface CurrencyPairRepository extends JpaRepository<CurrencyPair, Long> {
    Optional<CurrencyPair> findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);

    List<CurrencyPair> findByIsActiveTrue();

    List<CurrencyPair> findByFromCurrency(String fromCurrency);
}