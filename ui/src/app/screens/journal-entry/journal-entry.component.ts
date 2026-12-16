import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { LedgerService } from '../../services/ledger.service';

@Component({ selector: 'app-journal-entry', templateUrl: './journal-entry.component.html' })
export class JournalEntryComponent {
  debitAccount = '';
  creditAccount = '';
  amount = '0.00';

  constructor(private ledgerService: LedgerService, private router: Router) {}

  post(): void {
    this.ledgerService.postEntry({
      transactionIdentifier: `TX-${Date.now()}`,
      transactionDate: new Date().toISOString(),
      transactionType: 'LDIS',
      debtors: [{ accountNumber: this.debitAccount, amount: this.amount }],
      creditors: [{ accountNumber: this.creditAccount, amount: this.amount }]
    }).subscribe(() => this.router.navigate(['/']));
  }
}
