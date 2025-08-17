package dev.erik.exchange_rate.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import dev.erik.exchange_rate.integration.ExchangeRateClient;
import dev.erik.exchange_rate.model.ExchangeRate;
import dev.erik.exchange_rate.repository.ExchangeRateRepository;
import dev.erik.exchange_rate.worker.ExchangeRateProducer;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExchangeRateService {
  private final ExchangeRateRepository repository;
  private final ExchangeRateClient client;
  private final ExchangeRateProducer producer;
  
  public ExchangeRate getExchangeRate(String from, String to, LocalDate date) {
    return this.repository.findByFromCurrencyAndToCurrencyAndDate(from, to, date)
      .orElseGet(() -> {
        ExchangeRate rate = this.client.fetchRate(from, to, date);
        this.repository.save(rate);
        this.producer.send(rate); 
        return rate;
      });
  }
}
