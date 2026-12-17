import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { DadosCartaoForm, DetalhesCartao } from './dados-cartao';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class CartaoService {
  http: HttpClient = inject(HttpClient);

  //Observable é um tipo que representa uma coleção de valores futuros ou eventos. 
  //Ele é usado para lidar com operações assíncronas, como chamadas HTTP, eventos de usuário e fluxos de dados em tempo real.
  criar(dados: DadosCartaoForm): Observable<DetalhesCartao> {
    const url = 'http://localhost:8081/cartoes';
    return this.http.post<DetalhesCartao>(url, dados);
  }
}
