import { Component, ViewChild, viewChild, inject, signal } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { UIMessage } from '../ui-message/ui-message';
import { text } from 'stream/consumers';
import { Cliente } from '../../models/Cliente';
import { ClienteServices } from '../../services/cliente/cliente-services';
import { error } from 'console';

@Component({
  imports: [FormsModule, CommonModule, UIMessage],
  selector: 'app-cadastro',
  styleUrl: './cadastro.css',
  templateUrl: './cadastro.html',
})
export class Cadastro {
  private router = inject(Router);
  private clienteServices = inject(ClienteServices);
  @ViewChild('cadastroForm') form!: NgForm;
  triggerMessage = signal<boolean>(false);
  messageText = signal<string>('');

  signUp() : void {
    if(this.checkPasswordConfirm()) {
      this.clienteServices.signUp(this.buildCliente()).subscribe({
        next: () => this.router.navigate(['/login']),
        error: (error) => this.throwMessage(error.error)
      });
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
        this.throwMessage("As senhas não coincidem");
        return false;
      }
      return true;
    }
    return false;
  }

  throwMessage(text : string) {
    this.messageText.set(text);
    this.triggerMessage.set(true);
  }
}
