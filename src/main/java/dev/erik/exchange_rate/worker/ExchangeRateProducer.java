package dev.erik.exchange_rate.worker;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import dev.erik.exchange_rate.config.RabbitConfig;
import dev.erik.exchange_rate.model.ExchangeRate;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ExchangeRateProducer {
  private final RabbitTemplate template;

  public void send(ExchangeRate rate) {
    this.template.convertAndSend(
      RabbitConfig.EXCHANGE_NAME,
      "exchange.rate." + rate.getFromCurrency() + "." + rate.getToCurrency(),
      rate
    );
  }
  
}
