import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CursosInterface } from '../interface/cursos';


@Injectable({
  providedIn: 'root',
})
export class CursoService {

  private http = inject(HttpClient);
  private url = 'http://localhost:8080/api/v1/cursos';

  findAll(): Observable<CursosInterface[]>{
    return this.http.get<CursosInterface[]>(this.url);
  }

  findById(id: String): Observable<CursosInterface>{
    return this.http.get<CursosInterface>(`${this.url}/${id}`);
  }

  save(curso: CursosInterface): Observable<CursosInterface>{
    return this.http.post<CursosInterface>(this.url, curso);
  }

  update(id: String, curso: CursosInterface): Observable<CursosInterface>{
    return this.http.put<CursosInterface>(`${this.url}/${id}`, curso);
  }

  deleteById(id: String): Observable<CursosInterface>{
    return this.http.patch<CursosInterface>(`${this.url}/${id}/removeLogically`, {});
  }

  restoreById(id: String): Observable<CursosInterface>{
    return this.http.patch<CursosInterface>(`${this.url}/${id}/restoreLogically`, {});
  }

  delete(id: String): Observable<void>{
    return this.http.delete<void>(`${this.url}/${id}`);
  }

}
