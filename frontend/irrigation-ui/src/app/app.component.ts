import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatListModule } from '@angular/material/list';

@Component({
    selector: 'app-root',
    standalone: true,
    imports: [
        RouterModule,
        MatToolbarModule,
        MatButtonModule,
        MatIconModule,
        MatSidenavModule,
        MatListModule
    ],
    template: `
    <mat-toolbar color="primary">
      <span>🌱 Système d'Irrigation Intelligent</span>
      <span class="spacer"></span>
      <button mat-button routerLink="/dashboard">Dashboard</button>
      <button mat-button routerLink="/sensors">Capteurs</button>
      <button mat-button routerLink="/plots">Parcelles</button>
      <button mat-button routerLink="/history">Historique</button>
    </mat-toolbar>
    <router-outlet></router-outlet>
  `,
    styles: [`
    .spacer {
      flex: 1 1 auto;
    }
    mat-toolbar {
      box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }
  `]
})
export class AppComponent {
    title = 'Irrigation System';
}
