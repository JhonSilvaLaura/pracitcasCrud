import { Component, inject, OnInit, signal } from '@angular/core';
import { CursoService } from '../../core/service/curso-service';
import { CursosInterface } from '../../core/interface/cursos';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-cursos',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './cursos.html',
  styleUrl: './cursos.scss',
})
export class Cursos implements OnInit {

  private service = inject(CursoService);

  cursos = signal<CursosInterface[]>([]);
  formCurso: CursosInterface = {
    nombre: '',
    categoria: '',
    instructor: '',
    duracion: 0,
    modalidad: '',
    precio: 0,
    nivel: '',
    idioma: ''
  }
  isEditing: String | null = null;

  ngOnInit() {
    this.cargarCursos();
  }

  cargarCursos() {
    this.service.findAll().subscribe(data => this.cursos.set(data));
  }

  save() {
    if (this.isEditing) {
      this.service.update(this.isEditing, this.formCurso).subscribe(() => {
        this.cargarCursos();
        this.cleanForm();
      }
      );
    } else {
      this.service.save(this.formCurso).subscribe(() => {
        this.cargarCursos();
        this.cleanForm();
      });
    }
  }

  edit(curso: CursosInterface) {
    this.isEditing = curso.id!;
    this.formCurso = { ...curso };
  }

  removeLogically(id: String) {
    this.service.deleteById(id).subscribe(() => {
      this.cargarCursos();
    });
  }

  restoreLogically(id: String) {
    this.service.restoreById(id).subscribe(() => {
      this.cargarCursos();
    });
  }


  delete(id: String) {
    if (confirm("Estas seguro de eliminar este curso??")) {
      this.service.delete(id).subscribe(() => {
        this.cargarCursos();
      });
    }
  }

  cleanForm() {
    this.formCurso = {
      nombre: '',
      categoria: '',
      instructor: '',
      duracion: 0,
      modalidad: '',
      precio: 0,
      nivel: '',
      idioma: ''
    }
    this.isEditing = null;
  }

}
