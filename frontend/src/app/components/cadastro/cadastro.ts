import { Component, ViewChild, viewChild, inject, signal } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { UIMessage } from '../ui-message/ui-message';
import { Cliente } from '../../models/Cliente';
import { ClienteServices } from '../../services/cliente/cliente-services';
import { SharedServices } from '../../services/shared-services';
import { MessageServices } from '../../services/message-services';

@Component({
  imports: [FormsModule, CommonModule, UIMessage],
  selector: 'app-cadastro',
  styleUrl: './cadastro.css',
  templateUrl: './cadastro.html',
})
export class Cadastro {
  private router = inject(Router);
  private clienteServices = inject(ClienteServices);
  private sharedServices = inject(SharedServices);
  private messageServices = inject(MessageServices);
  @ViewChild('cadastroForm') form!: NgForm;

  signUp() : void {
    if(this.checkPasswordConfirm()) {
      try {
        this.clienteServices.signUp(this.buildCliente()).subscribe({
          next: () => {
            this.messageServices.throwMessage("Sua conta foi cadastrada com sucesso.", "success");
            this.sharedServices.msgBeforeRedirect(2000, "/login");
          },
          error: (error) => this.messageServices.throwMessage(error.error, "danger")
        });
      }
      catch(e : unknown) {
        this.messageServices.throwMessage('Algo deu errado. Tente novamente mais tarde', "danger");
      }
    }
  }

  buildCliente() : Cliente {
    let aux = this.form.value;
    return {
      name: aux.name.trim(),
      password: aux.password.trim(),
      email: aux.email.trim(),
      cpf: aux.cpf.trim(),
      phoneNumber: aux.phoneNumber.trim()
    }
  }

  checkPasswordConfirm() : boolean {
    if(!this.form.invalid) {
      if(this.form.value.password !== this.form.value.confirmPassword) {
        this.messageServices.throwMessage("As senhas não coincidem", "danger");
        return false;
      }
      return true;
    }
    return false;
  }

}
