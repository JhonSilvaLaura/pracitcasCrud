import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Employees } from './feature/employees/employees';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,Employees],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('front-CrudEmployees');
}
