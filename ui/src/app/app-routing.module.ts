import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LedgerListComponent } from './screens/ledger-list/ledger-list.component';
import { JournalEntryComponent } from './screens/journal-entry/journal-entry.component';
import { TrialBalanceComponent } from './screens/trial-balance/trial-balance.component';

const routes: Routes = [
  { path: '', component: LedgerListComponent },
  { path: 'journal/new', component: JournalEntryComponent, data: { roles: ['accountant'] } },
  { path: 'trial-balance', component: TrialBalanceComponent, data: { roles: ['auditor'] } }
];

@NgModule({ imports: [RouterModule.forRoot(routes)], exports: [RouterModule] })
export class AppRoutingModule {}
