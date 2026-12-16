import { Component, OnInit } from '@angular/core';
import { LedgerService, Ledger } from '../../services/ledger.service';

@Component({ selector: 'app-ledger-list', templateUrl: './ledger-list.component.html' })
export class LedgerListComponent implements OnInit {
  ledgers: Ledger[] = [];

  constructor(private ledgerService: LedgerService) {}

  ngOnInit(): void {
    this.ledgerService.ledgers().subscribe((l) => (this.ledgers = l));
  }
}
