import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface Ledger { identifier: string; name: string; type: string; }
export interface JournalLine { accountNumber: string; amount: string; }
export interface JournalEntry {
  transactionIdentifier: string;
  transactionDate: string;
  transactionType: string;
  debtors: JournalLine[];
  creditors: JournalLine[];
}

@Injectable({ providedIn: 'root' })
export class LedgerService {
  constructor(private http: HttpClient) {}

  ledgers(): Observable<Ledger[]> {
    return this.http.get<Ledger[]>(`${environment.accountingApiUrl}/ledgers`);
  }

  ledger(ledgerId: string): Observable<Ledger> {
    return this.http.get<Ledger>(`${environment.accountingApiUrl}/ledgers/${ledgerId}`);
  }

  postEntry(entry: JournalEntry): Observable<void> {
    return this.http.post<void>(`${environment.accountingApiUrl}/journal`, entry);
  }

  trialBalance(): Observable<unknown> {
    return this.http.get(`${environment.accountingApiUrl}/trialbalance`);
  }
}
