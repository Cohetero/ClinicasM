package com.mx.Medicos.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MEDICOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medico {
	@Id
	@Column(name = "ID_MEDICO")
	private int idMedico;
	private String nombre;
	private String apellido;
	private String genero;
	private String especialidad;
	private String area;
	@Column(name = "NUMERO_CLINICA")
	private long numeroClinica;
}
