import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Service {
  id: number;
  nombre: string;
  descripcion: string;
  duracion: number;
}

export interface Appointment {
  id: number;
  clienteNombre: string;
  clienteCorreo: string;
  fecha: string;
  hora: string;
  estado: 'PENDING' | 'DONE' | 'CANCELLED';
  servicio: Service;
}

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private apiUrl = 'http://localhost:8080';

  constructor(private http: HttpClient) {}

  getServices(): Observable<Service[]> {
    return this.http.get<Service[]>(`${this.apiUrl}/services`);
  }

  getAppointments(): Observable<Appointment[]> {
    return this.http.get<Appointment[]>(`${this.apiUrl}/appointments`);
  }

  createAppointment(appointment: any): Observable<Appointment> {
    return this.http.post<Appointment>(`${this.apiUrl}/appointments`, appointment);
  }

  updateStatus(id: number, status: 'DONE' | 'CANCELLED'): Observable<Appointment> {
    const params = new HttpParams().set('status', status);
    return this.http.patch<Appointment>(`${this.apiUrl}/appointments/${id}/status`, {}, { params });
  }

  deleteAppointment(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/appointments/${id}`);
  }
}