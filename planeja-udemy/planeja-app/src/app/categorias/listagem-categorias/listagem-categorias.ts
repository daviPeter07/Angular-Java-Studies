import { Component, inject, OnInit } from '@angular/core';
import { CategoriaService } from '../categoria-service';
import { Observable } from 'rxjs';
import { PageResult } from '../../common/pagination/page-result';
import { DetalhesCategoria } from '../dados-categoria';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { Header } from '../../common/components/header/header';

@Component({
  selector: 'app-listagem-categorias',
  imports: [CommonModule, RouterLink, Header],
  templateUrl: './listagem-categorias.html',
  styleUrl: './listagem-categorias.scss',
})
export class ListagemCategorias implements OnInit {
  toast = inject(ToastrService);
  service = inject(CategoriaService);
  //$ indica que a variavel é um Observable, ou seja, uma stream de dados que pode emitir valores ao longo do tempo.
  paginaAtual = 0;
  tamanhoPagina = 3;
  listagem$!: Observable<PageResult<DetalhesCategoria>>;

  ngOnInit(): void {
    this.listarCategorias();
  }

  listarCategorias() {
    this.listagem$ = this.service.listar(this.paginaAtual, this.tamanhoPagina);
  }

  navegar(pagina: number) {
    this.paginaAtual = pagina;
    this.listarCategorias();
  }

  navegarProximo(listagem: PageResult<DetalhesCategoria>) {
    if (!listagem.last) {
      this.navegar(listagem.number + 1);
    }
  }

  navegarAnterior(listagem: PageResult<DetalhesCategoria>) {
    if (!listagem.first) {
      this.navegar(listagem.number - 1);
    }
  }

  paginas(totalPages: number): number[] {
    return Array.from({ length: totalPages }, (valor, index) => index);
  }

  registroInicial(listagem: PageResult<DetalhesCategoria>) {
    if (listagem.totalElements === 0) {
      return 0;
    }
    return listagem.number * listagem.size + 1;
  }

  registroFinal(listagem: PageResult<DetalhesCategoria>) {
    if (listagem.totalElements === 0) {
      return 0;
    }
    return Math.min((listagem.number + 1) * listagem.size, listagem.totalElements);
  }

  mudarStatus(idCategoria: string) {
    this.service.mudarStatus(idCategoria).subscribe({
      next: () => {
        this.toast.success('Status da categoria alterado com sucesso!');
        this.listarCategorias(); // Atualiza a lista de categorias após a alteração do status
      },
      error: () => {
        alert('Erro ao mudar status da categoria.');
      },
    });
  }
}
