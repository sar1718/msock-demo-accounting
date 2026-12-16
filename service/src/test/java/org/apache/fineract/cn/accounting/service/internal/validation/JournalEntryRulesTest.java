/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting).
 */
package org.apache.fineract.cn.accounting.service.internal.validation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import org.apache.fineract.cn.accounting.api.v1.domain.Creditor;
import org.apache.fineract.cn.accounting.api.v1.domain.Debtor;
import org.apache.fineract.cn.accounting.api.v1.domain.JournalEntry;
import org.junit.Assert;
import org.junit.Test;

public class JournalEntryRulesTest {

  private final JournalEntryRules rules = new JournalEntryRules(100, new BigDecimal("50000000"), 31);

  private static JournalEntry entry(final String debit, final String credit) {
    final JournalEntry entry = new JournalEntry();
    entry.setTransactionIdentifier("TX-1");
    entry.setTransactionDate(LocalDate.now() + "T10:00:00Z");
    entry.setDebtors(Collections.singleton(new Debtor("1001", debit)));
    entry.setCreditors(Collections.singleton(new Creditor("7001", credit)));
    return entry;
  }

  @Test
  public void balancedEntryPasses() {
    rules.check(entry("100.00", "100.00"));
  }

  @Test
  public void unbalancedEntryIsRefused() {
    try {
      rules.check(entry("100.00", "90.00"));
      Assert.fail("expected JE-03");
    } catch (final JournalEntryRuleException e) {
      Assert.assertEquals("JE-03", e.getRuleCode());
    }
  }

  @Test
  public void zeroAmountIsRefused() {
    try {
      rules.check(entry("0", "0"));
      Assert.fail("expected JE-02");
    } catch (final JournalEntryRuleException e) {
      Assert.assertEquals("JE-02", e.getRuleCode());
    }
  }

  @Test
  public void entryOverPostingLimitIsRefused() {
    try {
      rules.check(entry("60000000", "60000000"));
      Assert.fail("expected JE-05");
    } catch (final JournalEntryRuleException e) {
      Assert.assertEquals("JE-05", e.getRuleCode());
    }
  }
}
