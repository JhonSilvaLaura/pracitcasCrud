import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Estudiantes } from "./feature/estudiantes/estudiantes";

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Estudiantes],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('front-CrudEstudiantes');
}
