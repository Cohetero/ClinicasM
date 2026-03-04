package com.mx.Pacientes.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Pacientes.entidad.Paciente;

public interface PacienteDao extends JpaRepository<Paciente, String>{
	List<Paciente> findByIdMedico(int idMedico);
	
	List<Paciente> findByNumeroClinica(long numeroClinica);
}
