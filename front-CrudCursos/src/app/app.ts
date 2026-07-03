import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Cursos } from './feature/cursos/cursos';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,Cursos],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('front-CrudCursos');
}
