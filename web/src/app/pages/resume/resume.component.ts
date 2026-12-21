import { Component, OnInit, signal } from '@angular/core';
import { RouterModule } from '@angular/router';
import { TokenStorageService } from 'src/app/core/services/token-storage.service';

export interface UserMenuItem {
  label?: string;
  separator?: boolean;
  routerLink?: string[];
  command?: () => void;
}

@Component({
  selector: 'app-resume',
  standalone: true,
  imports: [RouterModule],
  templateUrl: './resume.component.html',
  styleUrls: ['./resume.component.css'],
})
export class ResumeComponent implements OnInit {
  items: UserMenuItem[] = [];
  usuario = '';
  readonly menuOpen = signal(false);

  constructor(private readonly token: TokenStorageService) {}

  toggleMenu(): void {
    this.menuOpen.update((v) => !v);
  }

  loginOut() {
    this.menuOpen.set(false);
    this.token.signOut();
  }

  ngOnInit(): void {
    const usuario = this.token.obtenerUsuario();
    this.usuario = usuario.nombres;
    this.items = [
      { label: usuario.user },
      { label: usuario.estado },
      { label: usuario.telefono },
      { separator: true },
      {
        label: 'Cerrar Sesión',
        routerLink: ['/login'],
        command: () => this.loginOut(),
      },
    ];
  }
}
