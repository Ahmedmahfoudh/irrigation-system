import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { ActionIrrigation } from '../models/models';

/**
 * Service for ActionIrrigation API calls
 */
@Injectable({
    providedIn: 'root'
})
export class IrrigationService {
    private apiUrl = `${environment.apiUrl}/api/actions`;

    constructor(private http: HttpClient) { }

    getAllActions(): Observable<ActionIrrigation[]> {
        return this.http.get<ActionIrrigation[]>(this.apiUrl);
    }

    getActionById(id: number): Observable<ActionIrrigation> {
        return this.http.get<ActionIrrigation>(`${this.apiUrl}/${id}`);
    }

    getActionsByParcelle(parcelleId: number): Observable<ActionIrrigation[]> {
        return this.http.get<ActionIrrigation[]>(`${this.apiUrl}/parcelle/${parcelleId}`);
    }

    createAction(action: ActionIrrigation): Observable<ActionIrrigation> {
        return this.http.post<ActionIrrigation>(this.apiUrl, action);
    }
}
