import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { employees } from '../interface/Employees';

@Injectable({
  providedIn: 'root',
})
export class EmployeesService {

  private http = inject(HttpClient);
  private baseURL = "http://localhost:8080/api/v1/employees";


  findAll() : Observable<employees[]> {
    return this.http.get<employees[]>(this.baseURL);
  }

  findById(id:String) : Observable<employees> {
    return this.http.get<employees>(`${this.baseURL}/${id}`);
  }

  save(employees: employees) : Observable<employees>{
    return this.http.post<employees>(this.baseURL, employees);
  }

  update(id: String, employees: employees): Observable<employees>{
    return this.http.put<employees>(`${this.baseURL}/${id}`, employees);
  }

  removeLogically(id:String) : Observable<employees> {
    return this.http.patch<employees>(`${this.baseURL}/${id}/removeStatus`, {});
  }

  restoreLogically(id:String) : Observable<employees>{
    return this.http.patch<employees>(`${this.baseURL}/${id}/restoreStatus`, {});
  }

  delete(id:String): Observable<void>{
    return this.http.delete<void>(`${this.baseURL}/${id}`);
  }

}
