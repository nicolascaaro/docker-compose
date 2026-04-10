import { Component, signal, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Service, Appointment } from './api.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {

  services = signal<Service[]>([]);
  appointments = signal<Appointment[]>([]);
  filteredAppointments = signal<Appointment[]>([]);

  filterStatus = signal<'ALL' | 'PENDING' | 'DONE' | 'CANCELLED'>('ALL');

  newAppointment = signal({
    clienteNombre: '',
    clienteCorreo: '',
    fecha: '',
    hora: '',
    servicioId: 0
  });

  loading = signal(false);
  error = signal('');

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.loadServices();
    this.loadAppointments();
  }

  loadServices() {
    this.api.getServices().subscribe({
      next: (data) => this.services.set(data),
      error: () => this.error.set('Error al cargar servicios')
    });
  }

  loadAppointments() {
    this.loading.set(true);
    this.api.getAppointments().subscribe({
      next: (data) => {
        this.appointments.set(data);
        this.applyFilter();
        this.loading.set(false);
      },
      error: () => {
        this.error.set('Error al cargar citas');
        this.loading.set(false);
      }
    });
  }

  applyFilter() {
    const status = this.filterStatus();
    if (status === 'ALL') {
      this.filteredAppointments.set(this.appointments());
    } else {
      this.filteredAppointments.set(
        this.appointments().filter(a => a.estado === status)
      );
    }
  }

  createAppointment() {
    const form = this.newAppointment();
    if (!form.clienteNombre || !form.clienteCorreo || !form.fecha || !form.hora || !form.servicioId) {
      alert('Por favor completa todos los campos');
      return;
    }

    const payload = {
      clienteNombre: form.clienteNombre,
      clienteCorreo: form.clienteCorreo,
      fecha: form.fecha,
      hora: form.hora,
      servicio: { id: form.servicioId }
    };

    this.api.createAppointment(payload).subscribe({
      next: () => {
        alert('¡Cita registrada con éxito!');
        this.newAppointment.set({ clienteNombre: '', clienteCorreo: '', fecha: '', hora: '', servicioId: 0 });
        this.loadAppointments();
      },
      error: (err) => alert('Error al registrar cita: ' + err.message)
    });
  }

  markAsDone(id: number) {
    if (confirm('¿Marcar esta cita como atendida?')) {
      this.api.updateStatus(id, 'DONE').subscribe(() => this.loadAppointments());
    }
  }

  cancelAppointment(id: number) {
    if (confirm('¿Cancelar esta cita?')) {
      this.api.deleteAppointment(id).subscribe(() => this.loadAppointments());
    }
  }

  changeFilter(status: 'ALL' | 'PENDING' | 'DONE' | 'CANCELLED') {
    this.filterStatus.set(status);
    this.applyFilter();
  }
}