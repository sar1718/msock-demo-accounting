import { Component, OnInit } from '@angular/core';
import { LedgerService } from '../../services/ledger.service';

@Component({ selector: 'app-trial-balance', templateUrl: './trial-balance.component.html' })
export class TrialBalanceComponent implements OnInit {
  trialBalance: unknown;

  constructor(private ledgerService: LedgerService) {}

  ngOnInit(): void {
    this.ledgerService.trialBalance().subscribe((t) => (this.trialBalance = t));
  }
}
