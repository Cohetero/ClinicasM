package com.mx.Pacientes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicaModel {
	private long numero;
	private String nombre;
	private String ciudad;
}
