import { Component, inject, ViewChild } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { MessageServices } from '../../services/message-services';
import { ClienteServices } from '../../services/cliente/cliente-services';
import { LoginReq } from '../../DTOs/LoginReq';
import { UIMessage } from '../ui-message/ui-message';
import { LocalStorageServices } from '../../services/local-storage-services';

@Component({
  imports: [FormsModule, CommonModule, UIMessage],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  @ViewChild('loginForm') form!: NgForm;
  private router = inject(Router);
  private messageServices = inject(MessageServices);
  private clienteServices = inject(ClienteServices);
  private localStrServices = inject(LocalStorageServices);

  login() : void {
    this.clienteServices.login(this.buildLoginReq()).subscribe({
      next: (data) => {
        this.localStrServices.setItem("cliente", data);
        window.location.href = '/vitrine';
      },
      error: (error) => this.messageServices.throwMessage(error.error, "danger")
    });
  }

  buildLoginReq() : LoginReq {
      let aux = this.form.value;
      return {
        password: aux.password.trim(),
        email: aux.email.trim(),
      }
    }
}
