/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting). Based on Apache Fineract CN accounting.
 */
package org.apache.fineract.cn.accounting.service.internal.job;

import io.micrometer.core.annotation.Timed;
import java.math.BigDecimal;
import org.apache.fineract.cn.accounting.api.v1.domain.financial.statement.TrialBalance;
import org.apache.fineract.cn.accounting.service.internal.repository.AccountBalanceJdbcRepository;
import org.apache.fineract.cn.accounting.service.internal.service.TrialBalanceService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Every night at 01:00 takes a trial balance and stores the totals, so month-end close can compare snapshots.
 */
@Component
public class TrialBalanceSnapshotJob {

  private final TrialBalanceService trialBalanceService;
  private final AccountBalanceJdbcRepository accountBalanceJdbcRepository;

  public TrialBalanceSnapshotJob(final TrialBalanceService trialBalanceService,
                                 final AccountBalanceJdbcRepository accountBalanceJdbcRepository) {
    this.trialBalanceService = trialBalanceService;
    this.accountBalanceJdbcRepository = accountBalanceJdbcRepository;
  }

  @Scheduled(cron = "0 0 1 * * *")
  @Timed(value = "accounting.trialbalance.snapshot", description = "Time taken by the nightly trial balance snapshot")
  public void takeSnapshot() {
    final TrialBalance trialBalance = trialBalanceService.getTrialBalance(false);
    final BigDecimal debit = trialBalance.getDebitTotal();
    final BigDecimal credit = trialBalance.getCreditTotal();
    if (debit.compareTo(credit) != 0) {
      throw new IllegalStateException("Trial balance does not balance: debits and credits differ.");
    }
    accountBalanceJdbcRepository.recordSnapshot("ALL", debit, credit);
  }
}
