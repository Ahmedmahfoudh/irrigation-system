import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { CapteurService } from '../../core/services/capteur.service';
import { Capteur, TypeCapteur, EtatCapteur } from '../../core/models/models';

@Component({
    selector: 'app-sensors',
    standalone: true,
    imports: [
        CommonModule,
        FormsModule,
        MatTableModule,
        MatButtonModule,
        MatIconModule,
        MatCardModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule
    ],
    template: `
    <div class="sensors-container">
      <h1>Gestion des Capteurs</h1>
      
      <mat-card class="form-card">
        <h3>{{ editMode ? 'Modifier' : 'Nouveau' }} Capteur</h3>
        <form #capteurForm="ngForm" (ngSubmit)="saveCapteur()">
          <mat-form-field>
            <mat-label>Type</mat-label>
            <mat-select [(ngModel)]="currentCapteur.type" name="type" required>
              <mat-option value="HUMIDITE">Humidité</mat-option>
              <mat-option value="TEMPERATURE">Température</mat-option>
            </mat-select>
          </mat-form-field>
          
          <mat-form-field>
            <mat-label>Localisation</mat-label>
            <input matInput [(ngModel)]="currentCapteur.localisation" name="localisation" required>
          </mat-form-field>
          
          <mat-form-field>
            <mat-label>État</mat-label>
            <mat-select [(ngModel)]="currentCapteur.etat" name="etat" required>
              <mat-option value="ACTIF">Actif</mat-option>
              <mat-option value="INACTIF">Inactif</mat-option>
              <mat-option value="EN_PANNE">En panne</mat-option>
            </mat-select>
          </mat-form-field>
          
          <div class="actions">
            <button mat-raised-button color="primary" type="submit">{{ editMode ? 'Modifier' : 'Créer' }}</button>
            <button mat-button type="button" (click)="resetForm()">Annuler</button>
          </div>
        </form>
      </mat-card>

      <mat-card>
        <h3>Liste des Capteurs</h3>
        <table mat-table [dataSource]="capteurs" class="mat-elevation-z2">
          <ng-container matColumnDef="id">
            <th mat-header-cell *matHeaderCellDef>ID</th>
            <td mat-cell *matCellDef="let capteur">{{ capteur.id }}</td>
          </ng-container>
          
          <ng-container matColumnDef="type">
            <th mat-header-cell *matHeaderCellDef>Type</th>
            <td mat-cell *matCellDef="let capteur">{{ capteur.type }}</td>
          </ng-container>
          
          <ng-container matColumnDef="localisation">
            <th mat-header-cell *matHeaderCellDef>Localisation</th>
            <td mat-cell *matCellDef="let capteur">{{ capteur.localisation }}</td>
          </ng-container>
          
          <ng-container matColumnDef="etat">
            <th mat-header-cell *matHeaderCellDef>État</th>
            <td mat-cell *matCellDef="let capteur">
              <span [class]="'status-' + capteur.etat">{{ capteur.etat }}</span>
            </td>
          </ng-container>
          
          <ng-container matColumnDef="actions">
            <th mat-header-cell *matHeaderCellDef>Actions</th>
            <td mat-cell *matCellDef="let capteur">
              <button mat-icon-button (click)="editCapteur(capteur)">
                <mat-icon>edit</mat-icon>
              </button>
              <button mat-icon-button color="warn" (click)="deleteCapteur(capteur.id!)">
                <mat-icon>delete</mat-icon>
              </button>
            </td>
          </ng-container>
          
          <tr mat-header-row *matHeaderRowDef="displayedColumns"></tr>
          <tr mat-row *matRowDef="let row; columns: displayedColumns;"></tr>
        </table>
      </mat-card>
    </div>
  `,
    styles: [`
    .sensors-container {
      padding: 20px;
      max-width: 1200px;
      margin: 0 auto;
    }
    h1 { color: #3f51b5; margin-bottom: 20px; }
    .form-card {
      margin-bottom: 20px;
      padding: 20px;
    }
    form {
      display: flex;
      flex-direction: column;
      gap: 15px;
    }
    .actions {
      display: flex;
      gap: 10px;
      justify-content: flex-end;
    }
    table {
      width: 100%;
    }
    .status-ACTIF { color: #4caf50; font-weight: bold; }
    .status-INACTIF { color: #757575; }
    .status-EN_PANNE { color: #f44336; font-weight: bold; }
  `]
})
export class SensorsComponent implements OnInit {
    capteurs: Capteur[] = [];
    currentCapteur: Capteur = this.getEmptyCapteur();
    editMode = false;
    displayedColumns = ['id', 'type', 'localisation', 'etat', 'actions'];

    constructor(private capteurService: CapteurService) { }

    ngOnInit() {
        this.loadCapteurs();
    }

    loadCapteurs() {
        this.capteurService.getAllCapteurs().subscribe({
            next: (data) => this.capteurs = data,
            error: (err) => console.error('Error loading capteurs:', err)
        });
    }

    saveCapteur() {
        if (this.editMode && this.currentCapteur.id) {
            this.capteurService.updateCapteur(this.currentCapteur.id, this.currentCapteur).subscribe({
                next: () => {
                    this.loadCapteurs();
                    this.resetForm();
                },
                error: (err) => console.error('Error updating capteur:', err)
            });
        } else {
            this.capteurService.createCapteur(this.currentCapteur).subscribe({
                next: () => {
                    this.loadCapteurs();
                    this.resetForm();
                },
                error: (err) => console.error('Error creating capteur:', err)
            });
        }
    }

    editCapteur(capteur: Capteur) {
        this.currentCapteur = { ...capteur };
        this.editMode = true;
    }

    deleteCapteur(id: number) {
        if (confirm('Voulez-vous vraiment supprimer ce capteur ?')) {
            this.capteurService.deleteCapteur(id).subscribe({
                next: () => this.loadCapteurs(),
                error: (err) => console.error('Error deleting capteur:', err)
            });
        }
    }

    resetForm() {
        this.currentCapteur = this.getEmptyCapteur();
        this.editMode = false;
    }

    getEmptyCapteur(): Capteur {
        return {
            type: TypeCapteur.HUMIDITE,
            localisation: '',
            etat: EtatCapteur.ACTIF
        };
    }
}
