import { ChangeDetectorRef, Component, OnInit } from '@angular/core';

import {
  UntypedFormGroup,
  UntypedFormControl,
  ReactiveFormsModule,
  FormsModule,
  Validators,
  UntypedFormBuilder,
} from '@angular/forms';
import { Router } from '@angular/router';

import { NotificationService } from 'src/app/shared/ui/notification.service';
import { ConfirmService } from 'src/app/shared/ui/confirm.service';
import { EmpleadoService } from 'src/app/core/services/empleado.service';
import { Empleado } from 'src/app/core/models/empleado';

@Component({
  selector: 'app-empleado',
  standalone: true,
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './empleado.component.html',
  styleUrls: ['./empleado.component.css'],
})
export class EmpleadoComponent implements OnInit {
  empleado: Empleado = new Empleado();
  seledtedEmpleado: Empleado = null;
  empleados: Empleado[] = [];
  formEmpleado: UntypedFormGroup | undefined;

  constructor(
    private readonly empleadoService: EmpleadoService,
    private readonly router: Router,
    private readonly fb: UntypedFormBuilder,
    private readonly messageService: NotificationService,
    private readonly confirmationService: ConfirmService,
    private readonly cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.obtenerEmpleados();
    this.formEmpleado = this.fb.group({
      idEmpleado: new UntypedFormControl(),
      dni: new UntypedFormControl(null, Validators.required),
      nombres: new UntypedFormControl(null, Validators.required),
      telefono: new UntypedFormControl(),
      estado: new UntypedFormControl(),
      user: new UntypedFormControl(null, Validators.required),
    });
  }

  obtenerEmpleados() {
    this.empleadoService.getAll().subscribe((array: Empleado[]) => {
      array.sort((a, b) => a.nombres.localeCompare(b.nombres));
      this.empleados = array;
      this.cdr.markForCheck();
    });
  }

  guardarEmpleado() {
    this.empleadoService.save(this.empleado).subscribe((empleado: Empleado) => {
      this.messageService.add({
        severity: 'success',
        summary: '¡Correcto!',
        detail: `El empleado ${empleado.nombres} ha sido guardado correctamente`,
      });
      this.validarEmpleado(empleado);
    });
  }

  validarEmpleado(empleado: Empleado) {
    const index = this.empleados.findIndex(
      (e) => e.idEmpleado === empleado.idEmpleado
    );
    if (index === -1) {
      this.empleados.push(empleado);
    } else {
      this.empleados[index] = empleado;
    }
    this.formEmpleado.reset();
    this.cdr.markForCheck();
  }

  cargarEmpleadoParaEditar() {
    if (this.seledtedEmpleado?.idEmpleado == null) {
      this.messageService.add({
        severity: 'warn',
        summary: '¡¡¡Advertencia!!!',
        detail: 'No ha seleccionado ningun empleado',
      });
    } else {
      this.formEmpleado.patchValue(this.seledtedEmpleado);
    }
  }

  eliminarEmpleado() {
    if (this.seledtedEmpleado?.idEmpleado == null) {
      this.messageService.add({
        severity: 'warn',
        summary: '¡¡¡Advertencia!!!',
        detail: 'No ha seleccionado ningun empleado',
      });
      return;
    }

    this.confirmationService.confirm({
      message: `¿Está seguro que desea eliminar el empleado ${this.seledtedEmpleado.nombres}?`,
      accept: () => {
        this.empleadoService
          .delete(this.seledtedEmpleado.idEmpleado)
          .subscribe((empleado: Empleado) => {
            this.messageService.add({
              severity: 'info',
              summary: 'Información',
              detail: `El empleado ${empleado.nombres} ha sido eliminado correctamente`,
            });
            this.validarEliminar(empleado);
          });
      },
    });
  }

  validarEliminar(empleado: Empleado) {
    const index = this.empleados.findIndex(
      (e) => e.idEmpleado === empleado.idEmpleado
    );
    if (index !== -1) {
      this.empleados.splice(index, 1);
    }
    this.cdr.markForCheck();
  }

  onEliminar(empleado: Empleado) {
    this.seledtedEmpleado = empleado;
    this.eliminarEmpleado();
  }

  onEditar(empleado: Empleado) {
    this.seledtedEmpleado = empleado;
    this.cargarEmpleadoParaEditar();
  }

  onCancelar() {
    this.formEmpleado.reset();
    this.seledtedEmpleado = null;
  }

  onGuardar() {
    this.empleado = this.formEmpleado.value;
    this.guardarEmpleado();
  }
}
