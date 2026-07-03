import { estudiante } from './../../core/Interface/estudiante';
import { Component, inject, OnInit, signal } from '@angular/core';
import { EstudianteService } from '../../core/Service/estudiante-service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-estudiantes',
  imports: [CommonModule,FormsModule],
  templateUrl: './estudiantes.html',
  styleUrl: './estudiantes.scss',
})
export class Estudiantes implements OnInit {

  private service = inject(EstudianteService);

  estudiante = signal<estudiante[]>([]);

  isEditing: String | null = null;

  estudianteForm: estudiante = {
    name: "",
    lastName: "",
    email: ""
  }

  ngOnInit() {
    this.loadEstudiantes()
  }


  loadEstudiantes() {
    this.service.findAll().subscribe(data => {
      this.estudiante.set(data);
      console.log("cargo los datos");
    });
  }

  save() {
    if (this.isEditing) {
      this.service.update(this.isEditing, this.estudianteForm).subscribe(
        () => {
          this.loadEstudiantes()
          this.limpiar()
        }
      )
    } else {
      this.service.save(this.estudianteForm).subscribe(
        () => {
          this.loadEstudiantes()
          this.limpiar()
        }
      )
    }
  }

  edit(e: estudiante) {
    this.isEditing = e.id!;
    this.estudianteForm = { ...e };
  }

  changeStatus(id: String) {
    this.service.changeStatus(id).subscribe(
              () => {
          this.loadEstudiantes()
          this.limpiar()
          console.log("estado en " + this.estudianteForm.status)
        }
    )
  }

  delete(id: String) {
    this.service.delete(id).subscribe(
              () => {
          this.loadEstudiantes()
          this.limpiar()
        }
    )
  }

  limpiar() {
    this.estudianteForm = {
      name: "",
      lastName: "",
      email: ""
    };
    this.isEditing = null;
  }



}
