import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';

interface CadastroCartaoForm {
  nome: FormControl<string>;
  bandeira: FormControl<string>;
}

@Component({
  selector: 'app-cadastro-cartao',
  imports: [ReactiveFormsModule],
  templateUrl: './cadastro-cartao.html',
  styleUrl: './cadastro-cartao.scss',
})
export class CadastroCartao implements OnInit {
  //ponto de exclamacao indica que a propriedade será inicializada posteriormente, evitando o erro de compilação "Property has no initializer and is not definitely assigned in the constructor."
  form!: FormGroup<CadastroCartaoForm>;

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
  }

  handleSubmit(): void {
    //retorna o objeto construido com os dados do form
    console.log(this.form.value);
  }
}
