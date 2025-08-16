package dev.erik.exchange_rate.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.erik.exchange_rate.model.ExchangeRate;

@Repository
public interface ExchangeRateRepository extends JpaRepository<ExchangeRate, Long> {
  Optional<ExchangeRate> findByFromCurrencyAndToCurrencyAndDate(
    String from, String to, LocalDate date
  );
  
}
