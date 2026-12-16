/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting). Based on Apache Fineract CN accounting.
 */
package org.apache.fineract.cn.accounting.service.internal.event;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Publishes every booked journal entry: to the shared Kafka topic that the loans service listens to, and to the
 * accounting-v1 JMS destination that older Fineract services listen to.
 */
@Component
public class JournalEntryPostedPublisher {

  private final KafkaTemplate<String, String> kafkaTemplate;
  private final JmsTemplate jmsTemplate;
  private final Counter published;

  public JournalEntryPostedPublisher(final KafkaTemplate<String, String> kafkaTemplate,
                                     final JmsTemplate jmsTemplate,
                                     final MeterRegistry meterRegistry) {
    this.kafkaTemplate = kafkaTemplate;
    this.jmsTemplate = jmsTemplate;
    this.published = Counter.builder("accounting.journal.entries.published")
        .description("Journal entries published to the shared topic")
        .register(meterRegistry);
  }

  public void publish(final String transactionIdentifier, final String payload) {
    kafkaTemplate.send("accounting.journal-entry-posted", transactionIdentifier, payload);
    jmsTemplate.convertAndSend("accounting-v1", payload);
    published.increment();
  }
}
