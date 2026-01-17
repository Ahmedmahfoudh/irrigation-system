import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Mesure } from '../models/models';

/**
 * Service for Mesure API calls
 */
@Injectable({
    providedIn: 'root'
})
export class MesureService {
    private apiUrl = `${environment.apiUrl}/api/mesures`;

    constructor(private http: HttpClient) { }

    getAllMesures(): Observable<Mesure[]> {
        return this.http.get<Mesure[]>(this.apiUrl);
    }

    getMesuresByCapteur(capteurId: number): Observable<Mesure[]> {
        return this.http.get<Mesure[]>(`${this.apiUrl}/capteur/${capteurId}`);
    }

    getLatestMesureByCapteur(capteurId: number): Observable<Mesure> {
        return this.http.get<Mesure>(`${this.apiUrl}/capteur/${capteurId}/latest`);
    }

    createMesure(mesure: Mesure): Observable<Mesure> {
        return this.http.post<Mesure>(this.apiUrl, mesure);
    }
}
