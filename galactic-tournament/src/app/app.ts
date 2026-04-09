import {Component, signal} from '@angular/core';
import {RouterLink, RouterLinkActive, RouterOutlet} from '@angular/router';
import {ButtonModule} from 'primeng/button';
import {ToastModule} from 'primeng/toast';
import {MessageService} from 'primeng/api';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet,
    RouterLink,
    RouterLinkActive,
    ButtonModule,
    ToastModule],
  providers: [MessageService],
  template: `
    <div class="app-header">
      <h1>{{ title() }}</h1>
      <nav>
        <a routerLink="/species" routerLinkActive="active">Especies</a>
        <a routerLink="/ranking" routerLinkActive="active">Ranking</a>
        <a routerLink="/create" routerLinkActive="active">Registrar</a>
        <a routerLink="/combat" routerLinkActive="active">Combates 1 vs 1</a>
        <a routerLink="/random" routerLinkActive="active">Simular Torneo</a>
      </nav>
    </div>
    <div class="app-content">
      <router-outlet></router-outlet>
    </div>
    <p-toast></p-toast>
  `,
  styles: [`
    .app-header {
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      padding: 20px;
      color: white;
    }
    .app-header h1 {
      margin: 0 0 15px 0;
    }
    nav a {
      color: white;
      text-decoration: none;
      margin-right: 20px;
      padding: 5px 10px;
      border-radius: 5px;
    }
    nav a:hover, nav a.active {
      background: rgba(255,255,255,0.2);
    }
    .app-content {
      padding: 20px;
      max-width: 1200px;
      margin: 0 auto;
    }
  `]
})
export class App {
  protected readonly title = signal('TORNEO GALACTICO');
}
