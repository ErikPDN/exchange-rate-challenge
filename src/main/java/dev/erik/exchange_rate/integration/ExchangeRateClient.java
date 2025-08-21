package dev.erik.exchange_rate.integration;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import dev.erik.exchange_rate.model.ExchangeRate;

@Component
public class ExchangeRateClient {
  private final WebClient webClient = WebClient.create("https://openexchangerates.org/api");

  @Value("${openexchangerates.api.key}")
  private String apiKey; 
  
  public ExchangeRate fetchRate(String from, String to, LocalDate date) {
    String endpoint = date.isEqual(LocalDate.now())
      ? "/latest.json"
      : "/historical/" + date + ".json";

    Map<String, Object> response = webClient.get()
      .uri(uriBuilder -> uriBuilder
        .path(endpoint)
        .queryParam("app_id", apiKey)
        .build())
      .retrieve()
      .bodyToMono(Map.class)
      .block();

    Map<String, Object> rates = (Map<String, Object>) response.get("rates");

    BigDecimal fromRate = new BigDecimal(rates.get(from).toString());
    BigDecimal toRate = new BigDecimal(rates.get(to).toString());
    BigDecimal rate = toRate.divide(fromRate, 6, RoundingMode.HALF_UP);

    ExchangeRate exchangeRate = new ExchangeRate();
    exchangeRate.setToCurrency(to);
    exchangeRate.setFromCurrency(from);
    exchangeRate.setDate(date);
    exchangeRate.setRate(rate);

    return exchangeRate;
  }
}
