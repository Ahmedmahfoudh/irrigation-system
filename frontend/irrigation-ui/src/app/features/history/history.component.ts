import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { IrrigationService } from '../../core/services/irrigation.service';
import { ActionIrrigation } from '../../core/models/models';

@Component({
    selector: 'app-history',
    standalone: true,
    imports: [
        CommonModule,
        MatTableModule,
        MatCardModule,
        MatIconModule
    ],
    template: `
    <div class="history-container">
      <h1>Historique des Actions d'Irrigation</h1>
      
      <mat-card>
        <table mat-table [dataSource]="actions" class="mat-elevation-z2">
          <ng-container matColumnDef="id">
            <th mat-header-cell *matHeaderCellDef>ID</th>
            <td mat-cell *matCellDef="let action">{{ action.id }}</td>
          </ng-container>
          
          <ng-container matColumnDef="parcelleId">
            <th mat-header-cell *matHeaderCellDef>Parcelle ID</th>
            <td mat-cell *matCellDef="let action">{{ action.parcelleId }}</td>
          </ng-container>
          
          <ng-container matColumnDef="dateDebut">
            <th mat-header-cell *matHeaderCellDef>Date Début</th>
            <td mat-cell *matCellDef="let action">{{ action.dateDebut | date:'short' }}</td>
          </ng-container>
          
          <ng-container matColumnDef="duree">
            <th mat-header-cell *matHeaderCellDef>Durée</th>
            <td mat-cell *matCellDef="let action">{{ action.duree }} min</td>
          </ng-container>
          
          <ng-container matColumnDef="volumeEau">
            <th mat-header-cell *matHeaderCellDef>Volume d'eau</th>
            <td mat-cell *matCellDef="let action">{{ action.volumeEau | number:'1.0-0' }} L</td>
          </ng-container>
          
          <ng-container matColumnDef="humidityValue">
            <th mat-header-cell *matHeaderCellDef>Humidité</th>
            <td mat-cell *matCellDef="let action">{{ action.humidityValue }}%</td>
          </ng-container>
          
          <ng-container matColumnDef="statut">
            <th mat-header-cell *matHeaderCellDef>Statut</th>
            <td mat-cell *matCellDef="let action">
              <span [class]="'status-' + action.statut">{{ action.statut }}</span>
            </td>
          </ng-container>
          
          <tr mat-header-row *matHeaderRowDef="displayedColumns"></tr>
          <tr mat-row *matRowDef="let row; columns: displayedColumns;"></tr>
        </table>
      </mat-card>
      
      <mat-card class="stats-card">
        <h3>Statistiques</h3>
        <div class="stats">
          <div class="stat-item">
            <mat-icon color="primary">water_drop</mat-icon>
            <div>
              <strong>{{ totalActions }}</strong>
              <p>Actions totales</p>
            </div>
          </div>
          <div class="stat-item">
            <mat-icon color="accent">opacity</mat-icon>
            <div>
              <strong>{{ totalWater | number:'1.0-0' }} L</strong>
              <p>Eau utilisée</p>
            </div>
          </div>
          <div class="stat-item">
            <mat-icon color="warn">schedule</mat-icon>
            <div>
              <strong>{{ totalDuration }} min</strong>
              <p>Durée totale</p>
            </div>
          </div>
        </div>
      </mat-card>
    </div>
  `,
    styles: [`
    .history-container {
      padding: 20px;
      max-width: 1400px;
      margin: 0 auto;
    }
    h1 { color: #3f51b5; margin-bottom: 20px; }
    table {
      width: 100%;
    }
    .status-EN_COURS { color: #ff9800; font-weight: bold; }
    .status-TERMINEE { color: #4caf50; font-weight: bold; }
    .status-ANNULEE { color: #f44336; font-weight: bold; }
    
    .stats-card {
      margin-top: 20px;
      padding: 20px;
    }
    .stats {
      display: flex;
      justify-content: space-around;
      margin-top: 20px;
    }
    .stat-item {
      display: flex;
      align-items: center;
      gap: 15px;
    }
    .stat-item strong {
      font-size: 24px;
      color: #3f51b5;
    }
    .stat-item p {
      margin: 0;
      color: #757575;
    }
  `]
})
export class HistoryComponent implements OnInit {
    actions: ActionIrrigation[] = [];
    displayedColumns = ['id', 'parcelleId', 'dateDebut', 'duree', 'volumeEau', 'humidityValue', 'statut'];

    totalActions = 0;
    totalWater = 0;
    totalDuration = 0;

    constructor(private irrigationService: IrrigationService) { }

    ngOnInit() {
        this.loadHistory();
    }

    loadHistory() {
        this.irrigationService.getAllActions().subscribe({
            next: (data) => {
                this.actions = data;
                this.calculateStats();
            },
            error: (err) => console.error('Error loading history:', err)
        });
    }

    calculateStats() {
        this.totalActions = this.actions.length;
        this.totalWater = this.actions.reduce((sum, action) => sum + action.volumeEau, 0);
        this.totalDuration = this.actions.reduce((sum, action) => sum + action.duree, 0);
    }
}
