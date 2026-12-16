/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting). Based on Apache Fineract CN accounting.
 */
package org.apache.fineract.cn.accounting.service.internal.health;

import org.apache.fineract.cn.accounting.service.internal.repository.LedgerRepository;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * Reports the service down when the ledger store cannot be read.
 */
@Component
public class LedgerHealthIndicator implements HealthIndicator {

  private final LedgerRepository ledgerRepository;

  public LedgerHealthIndicator(final LedgerRepository ledgerRepository) {
    this.ledgerRepository = ledgerRepository;
  }

  @Override
  public Health health() {
    try {
      return Health.up().withDetail("ledgers", ledgerRepository.count()).build();
    } catch (final RuntimeException e) {
      return Health.down(e).build();
    }
  }
}
