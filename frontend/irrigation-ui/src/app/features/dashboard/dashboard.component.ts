import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatGridListModule } from '@angular/material/grid-list';
import { CapteurService } from '../../core/services/capteur.service';
import { MesureService } from '../../core/services/mesure.service';
import { IrrigationService } from '../../core/services/irrigation.service';
import { Capteur, Mesure, ActionIrrigation, StatutAction } from '../../core/models/models';

@Component({
    selector: 'app-dashboard',
    standalone: true,
    imports: [
        CommonModule,
        MatCardModule,
        MatButtonModule,
        MatIconModule,
        MatGridListModule
    ],
    template: `
    <div class="dashboard-container">
      <h1>Dashboard - Vue d'ensemble</h1>
      
      <mat-grid-list cols="3" rowHeight="200px" gutterSize="16px">
        <mat-grid-tile>
          <mat-card>
            <mat-card-header>
              <mat-icon color="primary">sensors</mat-icon>
              <mat-card-title>Capteurs</mat-card-title>
            </mat-card-header>
            <mat-card-content>
              <h2>{{ capteurs.length }}</h2>
              <p>Capteurs installés</p>
              <p *ngIf="activeCapteurs > 0" class="success">{{ activeCapteurs }} actifs</p>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>

        <mat-grid-tile>
          <mat-card>
            <mat-card-header>
              <mat-icon color="accent">water_drop</mat-icon>
              <mat-card-title>Actions d'irrigation</mat-card-title>
            </mat-card-header>
            <mat-card-content>
              <h2>{{ actions.length }}</h2>
              <p>Total des actions</p>
              <p *ngIf="activeActions > 0" class="warning">{{ activeActions }} en cours</p>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>

        <mat-grid-tile>
          <mat-card>
            <mat-card-header>
              <mat-icon color="warn">insights</mat-icon>
              <mat-card-title>Dernières mesures</mat-card-title>
            </mat-card-header>
            <mat-card-content>
              <h2>{{ mesures.length }}</h2>
              <p>Mesures enregistrées</p>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>
      </mat-grid-list>

      <div class="recent-section">
        <h2>Actions récentes d'irrigation</h2>
        <mat-card *ngFor="let action of recentActions" class="action-card">
          <mat-card-content>
            <div class="action-info">
              <span><strong>Parcelle ID:</strong> {{ action.parcelleId }}</span>
              <span><strong>Statut:</strong> <span [class]="'status-' + action.statut">{{ action.statut }}</span></span>
              <span><strong>Durée:</strong> {{ action.duree }} min</span>
              <span><strong>Volume:</strong> {{ action.volumeEau | number:'1.0-0' }} L</span>
              <span><strong>Humidité:</strong> {{ action.humidityValue }}%</span>
            </div>
          </mat-card-content>
        </mat-card>
      </div>
    </div>
  `,
    styles: [`
    .dashboard-container {
      padding: 20px;
      max-width: 1400px;
      margin: 0 auto;
    }
    h1 {
      margin-bottom: 20px;
      color: #3f51b5;
    }
    mat-card {
      height: 100%;
      text-align: center;
    }
    mat-card-header {
      justify-content: center;
      margin-bottom: 20px;
    }
    mat-card h2 {
      font-size: 48px;
      margin: 10px 0;
      color: #3f51b5;
    }
    .success { color: #4caf50; font-weight: bold; }
    .warning { color: #ff9800; font-weight: bold; }
    
    .recent-section {
      margin-top: 30px;
    }
    .action-card {
      margin-bottom: 10px;
    }
    .action-info {
      display: flex;
      justify-content: space-around;
      flex-wrap: wrap;
    }
    .status-EN_COURS { color: #ff9800; font-weight: bold; }
    .status-TERMINEE { color: #4caf50; font-weight: bold; }
    .status-ANNULEE { color: #f44336; font-weight: bold; }
  `]
})
export class DashboardComponent implements OnInit {
    capteurs: Capteur[] = [];
    mesures: Mesure[] = [];
    actions: ActionIrrigation[] = [];
    recentActions: ActionIrrigation[] = [];
    activeCapteurs = 0;
    activeActions = 0;

    constructor(
        private capteurService: CapteurService,
        private mesureService: MesureService,
        private irrigationService: IrrigationService
    ) { }

    ngOnInit() {
        this.loadDashboardData();
    }

    loadDashboardData() {
        this.capteurService.getAllCapteurs().subscribe({
            next: (capteurs) => {
                this.capteurs = capteurs;
                this.activeCapteurs = capteurs.filter(c => c.etat === 'ACTIF').length;
            },
            error: (err) => console.error('Error loading capteurs:', err)
        });

        this.mesureService.getAllMesures().subscribe({
            next: (mesures) => this.mesures = mesures,
            error: (err) => console.error('Error loading mesures:', err)
        });

        this.irrigationService.getAllActions().subscribe({
            next: (actions) => {
                this.actions = actions;
                this.activeActions = actions.filter(a => a.statut === StatutAction.EN_COURS).length;
                this.recentActions = actions.slice(0, 5);
            },
            error: (err) => console.error('Error loading actions:', err)
        });
    }
}
