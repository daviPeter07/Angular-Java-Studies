import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CartaoService } from '../cartao-service';
import { DadosCartaoForm, DetalhesCartao } from '../dados-cartao';
import { ValidationErrorResponse } from '../../common/validation/validation-error-model';
import { CommonModule } from '@angular/common';
import { ToastrService } from 'ngx-toastr';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Observable } from 'rxjs';
import { Header } from '../../common/components/header/header';

interface CadastroCartaoForm {
  nome: FormControl<string>;
  bandeira: FormControl<string>;
}

@Component({
  selector: 'app-cadastro-cartao',
  imports: [ReactiveFormsModule, CommonModule, RouterLink, Header],
  templateUrl: './cadastro-cartao.html',
  styleUrl: './cadastro-cartao.scss',
})
export class CadastroCartao implements OnInit {
  //ponto de exclamacao indica que a propriedade será inicializada posteriormente, evitando o erro de compilação "Property has no initializer and is not definitely assigned in the constructor."
  form!: FormGroup<CadastroCartaoForm>;
  service = inject(CartaoService);
  toast = inject(ToastrService);
  rotaAtiva = inject(ActivatedRoute);
  idCartaoEdicao?: string | null;

  //metodo que instancia o formulario e define os campos do formulario com suas respectivas validações usando o FormControl e o FormGroup do Angular
  //formgroup é um grupo de controles de formulário, que pode conter outros grupos de controles ou controles individuais. Cada controle é representado por um FormControl, que é uma instância de uma classe que representa um campo de entrada no formulário.
  ngOnInit(): void {
    this.form = new FormGroup<CadastroCartaoForm>({
      //parametros do formControl, primeiro o estado inicial do campo, segundo um objeto com as propriedades nonNullable e validators.
      // NonNullable indica que o valor do campo não pode ser nulo,
      // e validators é um array de funções de validação que serão aplicadas ao campo.
      nome: new FormControl('', { nonNullable: true, validators: Validators.required }),
      bandeira: new FormControl('', { nonNullable: true, validators: Validators.required }),
    });

    this.carregarDadosEdicao();
  }

  carregarDadosEdicao() {
    this.idCartaoEdicao = this.rotaAtiva.snapshot.queryParamMap.get('id') || '';

    if (!this.idCartaoEdicao) {
      return;
    }

    this.service.obterPorId(this.idCartaoEdicao).subscribe({
      next: (cartao) => {
        this.form.patchValue({
          nome: cartao.nome,
          bandeira: cartao.bandeira,
        });
      },
      error: () => {
        this.toast.error('Erro ao carregar dados do cartão para edição.');
      },
    });
  }

  isFormInvalid(): boolean {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return true;
    } else {
      return false;
    }
  }

  handleSubmit(): void {
    if (this.isFormInvalid()) {
      return;
    }
    const dadosCartao = this.form.value as DadosCartaoForm;

    const requisicao: Observable<DetalhesCartao | void> = this.idCartaoEdicao
      ? this.service.atualizar(this.idCartaoEdicao, dadosCartao)
      : this.service.criar(dadosCartao);

    //retorna o objeto construido com os dados do form
    console.log(dadosCartao);
    //subscribe é um metodo que permite que você se inscreva em um Observable e receba notificações quando novos valores são emitidos. Ele aceita um objeto com três propriedades: next, error e complete, que são funções de callback que serão chamadas quando o Observable emitir um novo valor, ocorrer um erro ou completar a emissão de valores, respectivamente.
    requisicao.subscribe({
      //mesma tipagem do retorno da func de criar
      next: () => {
        this.toast.success('Cartão criado/atualizado com sucesso!');
        this.form.reset();
        this.idCartaoEdicao = null;
      },
      error: (error) => this.onApiError(error),
    });
  }

  private aplicarErrosValidacao(error: ValidationErrorResponse) {
    //foreach para percorrer o array de campos invalidos retornados
    error.camposInvalidos.forEach((ci) => {
      //pega o controle do formulario pelo nome do campo retornado na resposta de erro
      const control = this.form.get(ci.campo);
      //quando ele pega os campos invalidos, ele seta o erro no controle do formulario
      //usando o metodo setErrors(), que recebe um objeto com a chave do erro e o valor do erro. No caso, a chave é 'apiError' e o valor é a mensagem de erro retornada na resposta de erro.
      if (control) {
        control.setErrors({ apiError: ci.erro });
        //marca o campo como digitado para que o erro seja exibido na tela
        control.markAsTouched();
      }
    });
  }

  private onApiError(response: any): void {
    if (response.status === 422) {
      this.aplicarErrosValidacao(response.error);
      this.toast.error(
        'Existem campos inválidos no formulário. Por favor, verifique e corrija-os.',
      );
      return;
    }
    this.toast.error(
      'Ocorreu um erro ao processar a solicitação. Por favor, tente novamente mais tarde.',
    );
    console.error(response.error);
  }
}
