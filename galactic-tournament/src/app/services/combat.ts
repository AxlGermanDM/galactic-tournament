import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {CombatRequestModel} from '../models/combat/combat-request.model';
import {Observable} from 'rxjs';
import {CombatResponseModel} from '../models/combat/combat-response.model';
import {CombatRandomRequestModel} from '../models/combat/combat-random-request.model';
import {CombatRandomResponseModel} from '../models/combat/combat-random-response.model';
import {RankingModel} from '../models/ranking.model';

@Injectable({
  providedIn: 'root',
})
export class Combat {
  private apiUrl = 'http://localhost:8080/combats';

  constructor(private http: HttpClient) { }

  start(request: CombatRequestModel): Observable<CombatResponseModel> {
    return this.http.post<CombatResponseModel>(`${this.apiUrl}/start`, request);
  }

  random(request: CombatRandomRequestModel): Observable<CombatRandomResponseModel> {
    return this.http.post<CombatRandomResponseModel>(`${this.apiUrl}/random`, request);
  }

  getRanking(): Observable<RankingModel[]> {
    return this.http.get<RankingModel[]>(`${this.apiUrl}/ranking`);
  }
}
