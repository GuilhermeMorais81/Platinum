import { CommonModule } from '@angular/common';
import { Component, inject, ViewChild } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { ClienteServices } from '../../services/cliente/cliente-services';
import { MessageServices } from '../../services/message-services';
import { SharedServices } from '../../services/shared-services';
import { UIMessage } from '../ui-message/ui-message';
import { changePasswdReq } from '../../DTOs/changePasswdReq';


@Component({
  imports: [FormsModule, CommonModule, UIMessage],
  selector: 'app-atualizar-senha',
  styleUrl: './atualizar-senha.css',
  templateUrl: './atualizar-senha.html',
})
export class AtualizarSenha {
  @ViewChild('passwdForm') form!: NgForm;
  private clienteServices = inject(ClienteServices);
  private messageServices = inject(MessageServices);
  private sharedServices = inject(SharedServices);

  updatePassword() {
    this.clienteServices.updatePassword(this.buildPayload()).subscribe({
      next: () => {
        this.messageServices.throwMessage("Sua senha foi alterada com sucesso", "success");
        this.sharedServices.msgBeforeRedirect(2000, "/vitrine");
      },
      error: (error) => this.messageServices.throwMessage(error.error, "danger")
    });
  }

  buildPayload() : changePasswdReq {
    return {
      id: this.clienteServices.getId(),
      password: this.form.value.password
    }
  }
}
