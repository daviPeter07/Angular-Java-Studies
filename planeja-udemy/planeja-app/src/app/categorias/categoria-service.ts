import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { DadosCategoriaForm, DetalhesCategoria } from './dados-categoria';
import { Observable } from 'rxjs';
import { PageResult } from '../common/pagination/page-result';

@Injectable({
  providedIn: 'root',
})
export class CategoriaService {
  http: HttpClient = inject(HttpClient);
  baseUrl = 'http://localhost:8081/categorias';

  //Observable é um tipo que representa uma coleção de valores futuros ou eventos.
  //Ele é usado para lidar com operações assíncronas, como chamadas HTTP, eventos de usuário e fluxos de dados em tempo real.
  criar(dados: DadosCategoriaForm): Observable<DetalhesCategoria> {
    return this.http.post<DetalhesCategoria>(this.baseUrl, dados);
  }

  listar(page: number = 0, size: number = 10): Observable<PageResult<DetalhesCategoria>> {
    const url = `${this.baseUrl}?page=${page}&size=${size}`;
    return this.http.get<PageResult<DetalhesCategoria>>(url);
  }

  mudarStatus(id: string): Observable<void> {
    return this.http.patch<void>(`${this.baseUrl}/${id}/status`, null);
  }
}
