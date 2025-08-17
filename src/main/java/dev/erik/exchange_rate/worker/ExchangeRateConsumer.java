package dev.erik.exchange_rate.worker;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import dev.erik.exchange_rate.config.RabbitConfig;
import dev.erik.exchange_rate.model.ExchangeRate;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ExchangeRateConsumer {
  
  @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
  public void receive(ExchangeRate rate) {
    log.info("Receive from RabbitMQ: {} -> {} = {}",
      rate.getFromCurrency(),
      rate.getToCurrency(),
      rate.getRate()
    );
  }
  
}
