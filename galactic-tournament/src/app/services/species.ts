import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {SpeciesRequestModel} from '../models/species/species-request.model';
import {Observable} from 'rxjs';
import {SpeciesModel} from '../models/species/species.model';

@Injectable({
  providedIn: 'root',
})
export class Species {
  private apiUrl = 'http://localhost:8080/species';

  constructor(private http: HttpClient) { }

  create(request: SpeciesRequestModel): Observable<SpeciesModel> {
    return this.http.post<SpeciesModel>(`${this.apiUrl}/create`, request);
  }

  getAll(): Observable<SpeciesModel[]> {
    return this.http.get<SpeciesModel[]>(`${this.apiUrl}/all`);
  }
}
