/*
 * SPDX-License-Identifier: Apache-2.0
 * Added for the MSOCK founder demo (sar1718/msock-demo-accounting). Based on Apache Fineract CN accounting.
 */
package org.apache.fineract.cn.accounting.service.internal.validation;

/**
 * Raised when a journal entry breaks one of the posting rules in {@link JournalEntryRules}.
 */
public class JournalEntryRuleException extends RuntimeException {

  private final String ruleCode;

  public JournalEntryRuleException(final String ruleCode, final String message) {
    super(message);
    this.ruleCode = ruleCode;
  }

  public String getRuleCode() {
    return ruleCode;
  }
}
