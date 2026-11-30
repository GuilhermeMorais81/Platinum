import { Component, inject, ViewChild } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ClienteServices } from '../../services/cliente/cliente-services';
import { MessageServices } from '../../services/message-services';
import { UIMessage } from '../ui-message/ui-message';
import { email } from '@angular/forms/signals';

@Component({
  imports: [FormsModule, CommonModule, UIMessage],
  selector: 'app-esqueci-senha',
  styleUrl: './esqueci-senha.css',
  templateUrl: './esqueci-senha.html',
})
export class EsqueciSenha {
  @ViewChild('recoverForm') form!: NgForm;
  private clienteServices = inject(ClienteServices);
  private messageServices = inject(MessageServices);

  sendRecovery() : void { 
    let payload = {
      email: this.form.value.email
    }
    this.clienteServices.sendPasswordRecovery(payload).subscribe({
        next: 
          () => this.messageServices.throwMessage("Enviamos as instruções de recuperação ao seu email.", "success"),
        error: 
          (error) => this.messageServices.throwMessage(error.error, "danger")
    });
  }
}
