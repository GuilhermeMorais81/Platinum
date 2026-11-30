import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AtualizarSenha } from './atualizar-senha';

describe('AtualizarSenha', () => {
  let component: AtualizarSenha;
  let fixture: ComponentFixture<AtualizarSenha>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AtualizarSenha],
    }).compileComponents();

    fixture = TestBed.createComponent(AtualizarSenha);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
