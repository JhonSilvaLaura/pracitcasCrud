import { employees } from './../../core/interface/Employees';
import { Component, inject, OnInit, signal } from '@angular/core';
import { EmployeesService } from '../../core/service/employees-service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-employees',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './employees.html',
  styleUrl: './employees.scss',
})
export class Employees implements OnInit{

  private service = inject(EmployeesService);

  empl = signal<employees[]>([]);

  editing: String | null = null;

  formEmployees: employees = {
    firstName: "",
    lastName: "",
    email: "",
    phone: "",
    position: "",
    salary: 0,
    hireDate: new Date(),
    department: ""
  }

  ngOnInit(): void {
      this.loadEmployees();
  }

  // CARGAR DATOS

  loadEmployees(){
    this.service.findAll().subscribe(
      (data) => this.empl.set(data)
    )
  }

  // GUARDAR Y ACTUALIZAR DATOS

  save(){
    if(this.editing){
      this.service.update(this.editing, this.formEmployees).subscribe(
       () => {
          this.loadEmployees();
          this.cleanForm();
        }
      )
    }else{
      this.service.save(this.formEmployees).subscribe(
        () => {
          this.loadEmployees();
          this.cleanForm();
        }
      )
    }
  }

  // PERMITE EL HALLASGO DEL ID Y MANDA EL CUERPO DEL JSON

  edit(emplo: employees){
    this.editing = emplo.id!;
    this.formEmployees = {...emplo};
  }

  // ELIMINADO LOGICO

  removeLogically(id:String){
    this.service.removeLogically(id).subscribe(
      () => {
        this.loadEmployees();
        this.cleanForm();
      }
    )
  }

  // RESTAURADO LOGICO

  restoreLogically(id:String){
    this.service.restoreLogically(id).subscribe(
      () => {
        this.loadEmployees();
        this.cleanForm();
      }
    )
  }

  // ELIMINADO FISICO

  delete(id:String){
    this.service.delete(id).subscribe(
      () =>{
        this.loadEmployees();
        this.cleanForm();
      }
    )
  }

  // LIMPIAR FORMULARIO

  cleanForm(){
    this.formEmployees = {
      firstName: "",
      lastName: "",
      email: "",
      phone: "",
      position: "",
      salary: 0,
      hireDate: new Date(),
      department: ""
    }
    this.editing = null;
  }

}
