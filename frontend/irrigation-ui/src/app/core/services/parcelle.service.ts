import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Parcelle } from '../models/models';

/**
 * Service for Parcelle API calls
 */
@Injectable({
    providedIn: 'root'
})
export class ParcelleService {
    private apiUrl = `${environment.apiUrl}/api/parcelles`;

    constructor(private http: HttpClient) { }

    getAllParcelles(): Observable<Parcelle[]> {
        return this.http.get<Parcelle[]>(this.apiUrl);
    }

    getParcelleById(id: number): Observable<Parcelle> {
        return this.http.get<Parcelle>(`${this.apiUrl}/${id}`);
    }

    createParcelle(parcelle: Parcelle): Observable<Parcelle> {
        return this.http.post<Parcelle>(this.apiUrl, parcelle);
    }

    updateParcelle(id: number, parcelle: Parcelle): Observable<Parcelle> {
        return this.http.put<Parcelle>(`${this.apiUrl}/${id}`, parcelle);
    }

    deleteParcelle(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
