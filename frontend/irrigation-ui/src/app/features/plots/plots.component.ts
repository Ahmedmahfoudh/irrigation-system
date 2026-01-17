import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { ParcelleService } from '../../core/services/parcelle.service';
import { Parcelle } from '../../core/models/models';

@Component({
    selector: 'app-plots',
    standalone: true,
    imports: [
        CommonModule,
        FormsModule,
        MatTableModule,
        MatButtonModule,
        MatIconModule,
        MatCardModule,
        MatFormFieldModule,
        MatInputModule
    ],
    template: `
    <div class="plots-container">
      <h1>Gestion des Parcelles</h1>
      
      <mat-card class="form-card">
        <h3>{{ editMode ? 'Modifier' : 'Nouvelle' }} Parcelle</h3>
        <form #parcelleForm="ngForm" (ngSubmit)="saveParcelle()">
          <mat-form-field>
            <mat-label>Nom</mat-label>
            <input matInput [(ngModel)]="currentParcelle.nom" name="nom" required>
          </mat-form-field>
          
          <mat-form-field>
            <mat-label>Superficie (hectares)</mat-label>
            <input matInput type="number" [(ngModel)]="currentParcelle.superficie" name="superficie" required>
          </mat-form-field>
          
          <mat-form-field>
            <mat-label>Seuil minimum d'humidité (%)</mat-label>
            <input matInput type="number" [(ngModel)]="currentParcelle.seuilHumiditMin" name="seuilMin" required>
          </mat-form-field>
          
          <mat-form-field>
            <mat-label>Seuil maximum d'humidité (%)</mat-label>
            <input matInput type="number" [(ngModel)]="currentParcelle.seuilHumiditMax" name="seuilMax" required>
          </mat-form-field>
          
          <mat-form-field>
            <mat-label>ID Capteur (optionnel)</mat-label>
            <input matInput type="number" [(ngModel)]="currentParcelle.capteurId" name="capteurId">
          </mat-form-field>
          
          <div class="actions">
            <button mat-raised-button color="primary" type="submit">{{ editMode ? 'Modifier' : 'Créer' }}</button>
            <button mat-button type="button" (click)="resetForm()">Annuler</button>
          </div>
        </form>
      </mat-card>

      <mat-card>
        <h3>Liste des Parcelles</h3>
        <table mat-table [dataSource]="parcelles" class="mat-elevation-z2">
          <ng-container matColumnDef="id">
            <th mat-header-cell *matHeaderCellDef>ID</th>
            <td mat-cell *matCellDef="let parcelle">{{ parcelle.id }}</td>
          </ng-container>
          
          <ng-container matColumnDef="nom">
            <th mat-header-cell *matHeaderCellDef>Nom</th>
            <td mat-cell *matCellDef="let parcelle">{{ parcelle.nom }}</td>
          </ng-container>
          
          <ng-container matColumnDef="superficie">
            <th mat-header-cell *matHeaderCellDef>Superficie</th>
            <td mat-cell *matCellDef="let parcelle">{{ parcelle.superficie }} ha</td>
          </ng-container>
          
          <ng-container matColumnDef="seuils">
            <th mat-header-cell *matHeaderCellDef>Seuils Humidité</th>
            <td mat-cell *matCellDef="let parcelle">
              {{ parcelle.seuilHumiditMin }}% - {{ parcelle.seuilHumiditMax }}%
            </td>
          </ng-container>
          
          <ng-container matColumnDef="actions">
            <th mat-header-cell *matHeaderCellDef>Actions</th>
            <td mat-cell *matCellDef="let parcelle">
              <button mat-icon-button (click)="editParcelle(parcelle)">
                <mat-icon>edit</mat-icon>
              </button>
              <button mat-icon-button color="warn" (click)="deleteParcelle(parcelle.id!)">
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
    .plots-container {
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
  `]
})
export class PlotsComponent implements OnInit {
    parcelles: Parcelle[] = [];
    currentParcelle: Parcelle = this.getEmptyParcelle();
    editMode = false;
    displayedColumns = ['id', 'nom', 'superficie', 'seuils', 'actions'];

    constructor(private parcelleService: ParcelleService) { }

    ngOnInit() {
        this.loadParcelles();
    }

    loadParcelles() {
        this.parcelleService.getAllParcelles().subscribe({
            next: (data) => this.parcelles = data,
            error: (err) => console.error('Error loading parcelles:', err)
        });
    }

    saveParcelle() {
        if (this.editMode && this.currentParcelle.id) {
            this.parcelleService.updateParcelle(this.currentParcelle.id, this.currentParcelle).subscribe({
                next: () => {
                    this.loadParcelles();
                    this.resetForm();
                },
                error: (err) => console.error('Error updating parcelle:', err)
            });
        } else {
            this.parcelleService.createParcelle(this.currentParcelle).subscribe({
                next: () => {
                    this.loadParcelles();
                    this.resetForm();
                },
                error: (err) => console.error('Error creating parcelle:', err)
            });
        }
    }

    editParcelle(parcelle: Parcelle) {
        this.currentParcelle = { ...parcelle };
        this.editMode = true;
    }

    deleteParcelle(id: number) {
        if (confirm('Voulez-vous vraiment supprimer cette parcelle ?')) {
            this.parcelleService.deleteParcelle(id).subscribe({
                next: () => this.loadParcelles(),
                error: (err) => console.error('Error deleting parcelle:', err)
            });
        }
    }

    resetForm() {
        this.currentParcelle = this.getEmptyParcelle();
        this.editMode = false;
    }

    getEmptyParcelle(): Parcelle {
        return {
            nom: '',
            superficie: 0,
            seuilHumiditMin: 30,
            seuilHumiditMax: 70
        };
    }
}
