package com.mx.Pacientes.entidad;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Paciente {
	@Id
	private String curp;
	private String nombre;
	private String apellido;
	private LocalDate fechaNacimiento;
	private String genero;
	private double altura;
	private double peso;
	private int idMedico;
	private long numeroClinica;
}
