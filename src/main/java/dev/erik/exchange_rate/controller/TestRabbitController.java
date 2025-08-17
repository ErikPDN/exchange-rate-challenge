package dev.erik.exchange_rate.controller;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.erik.exchange_rate.model.ExchangeRate;
import dev.erik.exchange_rate.worker.ExchangeRateProducer;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class TestRabbitController {

    private final ExchangeRateProducer producer;

    @GetMapping("/test-rabbit")
    public String testRabbit() {
        ExchangeRate rate = new ExchangeRate();
        rate.setFromCurrency("USD");
        rate.setToCurrency("BRL");
        rate.setRate(BigDecimal.valueOf(5.25));
        rate.setDate(LocalDate.now());

        producer.send(rate);

        return "Mensagem enviada para RabbitMQ!";
    }
}
