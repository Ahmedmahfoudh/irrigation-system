import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Capteur } from '../models/models';

/**
 * Service for Capteur API calls
 */
@Injectable({
    providedIn: 'root'
})
export class CapteurService {
    private apiUrl = `${environment.apiUrl}/api/capteurs`;

    constructor(private http: HttpClient) { }

    getAllCapteurs(): Observable<Capteur[]> {
        return this.http.get<Capteur[]>(this.apiUrl);
    }

    getCapteurById(id: number): Observable<Capteur> {
        return this.http.get<Capteur>(`${this.apiUrl}/${id}`);
    }

    createCapteur(capteur: Capteur): Observable<Capteur> {
        return this.http.post<Capteur>(this.apiUrl, capteur);
    }

    updateCapteur(id: number, capteur: Capteur): Observable<Capteur> {
        return this.http.put<Capteur>(`${this.apiUrl}/${id}`, capteur);
    }

    deleteCapteur(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
