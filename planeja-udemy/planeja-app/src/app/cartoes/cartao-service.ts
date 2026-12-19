import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { DadosCartaoForm, DetalhesCartao } from './dados-cartao';
import { Observable } from 'rxjs';
import { PageResult } from '../common/pagination/page-result';

@Injectable({
  providedIn: 'root',
})
export class CartaoService {
  http: HttpClient = inject(HttpClient);
  baseUrl = 'http://localhost:8081/cartoes';

  //Observable é um tipo que representa uma coleção de valores futuros ou eventos.
  //Ele é usado para lidar com operações assíncronas, como chamadas HTTP, eventos de usuário e fluxos de dados em tempo real.
  criar(dados: DadosCartaoForm): Observable<DetalhesCartao> {
    return this.http.post<DetalhesCartao>(this.baseUrl, dados);
  }

  listar(page: number = 0, size: number = 10): Observable<PageResult<DetalhesCartao>> {
    const url = `${this.baseUrl}?page=${page}&size=${size}`;
    return this.http.get<PageResult<DetalhesCartao>>(url);
  }
  obterPorId(id: string) {
    return this.http.get<DetalhesCartao>(`${this.baseUrl}/${id}`);
  }

  atualizar(id: string, dados: DadosCartaoForm): Observable<void> {
    return this.http.put<void>(`${this.baseUrl}/${id}`, dados);
  }

  mudarStatus(id: string): Observable<void> {
    return this.http.patch<void>(`${this.baseUrl}/${id}/status`, null);
  }
}
