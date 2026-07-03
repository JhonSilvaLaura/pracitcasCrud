import { estudiante } from './../Interface/estudiante';
import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class EstudianteService {

  private http = inject(HttpClient);

  private baseUrl = "http://localhost:8080/api/v1/estudiantes"


  findAll() : Observable<estudiante[]> {
    return this.http.get<estudiante[]>(this.baseUrl);
  }

  findById(id:String): Observable<estudiante>{
    return this.http.get<estudiante>(`${this.baseUrl}/${id}`);
  }

  save(e: estudiante): Observable<estudiante>{
    return this.http.post<estudiante>(`${this.baseUrl}`, e);
  }

  update(id:String, e:estudiante) : Observable<estudiante> {
    return this.http.put<estudiante>(`${this.baseUrl}/${id}`, e);
  }

  changeStatus(id:String): Observable<estudiante>{
    return this.http.patch<estudiante>(`${this.baseUrl}/changeStatus/${id}`, {});
  }

  delete(id:String):Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }


}
