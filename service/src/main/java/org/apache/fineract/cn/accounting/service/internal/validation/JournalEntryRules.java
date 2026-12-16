/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting). Based on Apache Fineract CN accounting.
 */
package org.apache.fineract.cn.accounting.service.internal.validation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.apache.fineract.cn.accounting.api.v1.domain.Creditor;
import org.apache.fineract.cn.accounting.api.v1.domain.Debtor;
import org.apache.fineract.cn.accounting.api.v1.domain.JournalEntry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Double-entry posting rules every journal entry must pass before it is booked.
 *
 * <ul>
 *   <li>JE-01 every entry has at least one debtor and one creditor</li>
 *   <li>JE-02 no amount may be zero or negative</li>
 *   <li>JE-03 the debit side must equal the credit side</li>
 *   <li>JE-04 an entry may not hold more than the configured number of lines</li>
 *   <li>JE-05 a single entry may not move more than the configured posting limit</li>
 *   <li>JE-06 an entry may not be back-dated beyond the open accounting period</li>
 * </ul>
 */
@Component
public class JournalEntryRules {

  private final int maxLines;
  private final BigDecimal postingLimit;
  private final int openPeriodDays;

  public JournalEntryRules(@Value("${accounting.journal.max-lines:100}") final int maxLines,
                           @Value("${accounting.journal.posting-limit:50000000}") final BigDecimal postingLimit,
                           @Value("${accounting.journal.open-period-days:31}") final int openPeriodDays) {
    this.maxLines = maxLines;
    this.postingLimit = postingLimit;
    this.openPeriodDays = openPeriodDays;
  }

  public void check(final JournalEntry entry) {
    final List<Debtor> debtors = entry.getDebtors() == null ? new ArrayList<>() : new ArrayList<>(entry.getDebtors());
    final List<Creditor> creditors = entry.getCreditors() == null ? new ArrayList<>() : new ArrayList<>(entry.getCreditors());

    if (debtors.isEmpty() || creditors.isEmpty()) {
      throw new JournalEntryRuleException("JE-01", "A journal entry needs at least one debtor and one creditor.");
    }

    BigDecimal debitTotal = BigDecimal.ZERO;
    for (final Debtor debtor : debtors) {
      final BigDecimal amount = new BigDecimal(debtor.getAmount());
      if (amount.signum() <= 0) {
        throw new JournalEntryRuleException("JE-02", "Debtor amounts must be greater than zero.");
      }
      debitTotal = debitTotal.add(amount);
    }

    BigDecimal creditTotal = BigDecimal.ZERO;
    for (final Creditor creditor : creditors) {
      final BigDecimal amount = new BigDecimal(creditor.getAmount());
      if (amount.signum() <= 0) {
        throw new JournalEntryRuleException("JE-02", "Creditor amounts must be greater than zero.");
      }
      creditTotal = creditTotal.add(amount);
    }

    if (debitTotal.compareTo(creditTotal) != 0) {
      throw new JournalEntryRuleException("JE-03", "Total debits must equal total credits.");
    }

    if (debtors.size() + creditors.size() > maxLines) {
      throw new JournalEntryRuleException("JE-04", "A journal entry may not hold more than the allowed number of lines.");
    }

    if (debitTotal.compareTo(postingLimit) > 0) {
      throw new JournalEntryRuleException("JE-05", "A single journal entry may not exceed the posting limit.");
    }

    final LocalDate transactionDate = LocalDate.parse(entry.getTransactionDate().substring(0, 10));
    if (transactionDate.isBefore(LocalDate.now().minusDays(openPeriodDays))) {
      throw new JournalEntryRuleException("JE-06", "A journal entry may not be back-dated beyond the open accounting period.");
    }
  }
}
