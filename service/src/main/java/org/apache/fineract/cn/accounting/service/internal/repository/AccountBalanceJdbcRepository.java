/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting). Based on Apache Fineract CN accounting.
 */
package org.apache.fineract.cn.accounting.service.internal.repository;

import java.math.BigDecimal;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Keeps the running balance of an account in thoth_accounts. The loans service reads this table for its
 * balance check before a disbursement. Opening balances are set by migration V11.
 */
@Repository
public class AccountBalanceJdbcRepository {

  private final JdbcTemplate jdbcTemplate;
  private final AccountRepository accountRepository;

  public AccountBalanceJdbcRepository(final JdbcTemplate jdbcTemplate, final AccountRepository accountRepository) {
    this.jdbcTemplate = jdbcTemplate;
    this.accountRepository = accountRepository;
  }

  public void applyMovement(final String accountIdentifier, final BigDecimal amount) {
    final AccountEntity account = accountRepository.findByIdentifier(accountIdentifier);
    account.setBalance(account.getBalance() + amount.doubleValue());
    accountRepository.save(account);
  }

  public BigDecimal balanceOf(final String accountIdentifier) {
    return jdbcTemplate.queryForObject("SELECT balance FROM thoth_accounts WHERE identifier = ?", BigDecimal.class,
        accountIdentifier);
  }

  public void recordSnapshot(final String ledgerIdentifier, final BigDecimal debitTotal, final BigDecimal creditTotal) {
    jdbcTemplate.update(
        "INSERT INTO thoth_trial_balance_snapshots (ledger_identifier, debit_total, credit_total, taken_on) VALUES (?, ?, ?, CURRENT_TIMESTAMP)",
        ledgerIdentifier, debitTotal, creditTotal);
  }
}
