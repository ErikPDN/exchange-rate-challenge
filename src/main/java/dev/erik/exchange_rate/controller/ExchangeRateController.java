package dev.erik.exchange_rate.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.erik.exchange_rate.model.ExchangeRate;
import dev.erik.exchange_rate.service.ExchangeRateService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/exchange-rate")
@RequiredArgsConstructor
public class ExchangeRateController {
  private final ExchangeRateService exchangeRateService;
  
  @GetMapping
  public ExchangeRate getRate(
    @RequestParam String from,
    @RequestParam String to,
    @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
  ) {
    
    if (date == null) date = LocalDate.now(); 
    return this.exchangeRateService.getExchangeRate(from, to, date);
  }
}
