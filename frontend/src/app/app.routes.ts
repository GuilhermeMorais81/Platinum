import { Routes } from '@angular/router';
import { Vitrine } from './components/vitrine/vitrine';
import { Cadastro } from './components/cadastro/cadastro';
import { Detalhe } from './components/detalhe/detalhe';
import { Cesta } from './components/cesta/cesta';
import { Busca } from './components/busca/busca';
import { Login } from './components/login/login';
import { EsqueciSenha } from './components/esqueci-senha/esqueci-senha';
import path from 'node:path';
import { AtualizarSenha } from './atualizar-senha/atualizar-senha';

export const routes: Routes = [
    {path:"", component:Vitrine},
    {path:"vitrine", component:Vitrine},
    {path:"cadastro", component:Cadastro},
    {path:"games/:id", component:Detalhe},
    {path:"cesta", component:Cesta},
    {path:"busca", component:Busca},
    {path:"login", component:Login},
    {path:"esqueci-senha", component:EsqueciSenha},
    {path:"atualizar-senha", component:AtualizarSenha}
];
