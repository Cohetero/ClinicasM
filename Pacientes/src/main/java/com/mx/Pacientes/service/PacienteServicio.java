package com.mx.Pacientes.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mx.Pacientes.dao.PacienteDao;
import com.mx.Pacientes.dto.Respuesta;
import com.mx.Pacientes.entidad.Paciente;

@Service
public class PacienteServicio {
	private PacienteDao pacienteDao;
	
	public PacienteServicio(PacienteDao pacienteDao) {
		this.pacienteDao = pacienteDao;
	}
	
	public ResponseEntity<List<Paciente>> listar(){
		if(pacienteDao.findAll().isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(pacienteDao.findAll());
	}
	
	public Respuesta guardar(Paciente paciente) {
		Respuesta rs = new Respuesta();
		if(pacienteDao.existsById(paciente.getCurp())) {
			rs.setMensaje("El paciente no se agrego por que su curp ya existe");
			rs.setSuccess(false);
			rs.setObj(paciente.getCurp());
			return rs;
		}
		pacienteDao.save(paciente);
		rs.setMensaje("El paciente ha sido agregado");
		rs.setSuccess(true);
		rs.setObj(paciente);
		return rs;
	}
	
	public Respuesta editar(Paciente paciente) {
		Respuesta rs = new Respuesta();
		if(pacienteDao.existsById(paciente.getCurp())) {
			pacienteDao.save(paciente);
			rs.setMensaje("El paciente ha sido editado");
			rs.setSuccess(true);
			rs.setObj(paciente);
			return rs;
		}
		rs.setMensaje("El paciente que tratas de editar no existe");
		rs.setSuccess(false);
		rs.setObj(paciente.getCurp());
		return rs;
	}
	
	public Respuesta eliminar(String curp) {
		Respuesta rs = new Respuesta();
		Paciente paciente = pacienteDao.findById(curp).orElse(null);
		if(paciente == null) {
			rs.setMensaje("El paciente que tratas de eliminar no existe");
			rs.setSuccess(false);
			rs.setObj(curp);
			return rs;
		}
		rs.setObj(paciente);
		pacienteDao.delete(paciente);
		rs.setSuccess(true);
		rs.setMensaje("El paciente ha sido eliminado");
		return rs;
	}
	
	public ResponseEntity<Paciente>buscar(String curp){
		Paciente paciente = pacienteDao.findById(curp).orElse(null);
		if(paciente == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(paciente);
	}
	
	public ResponseEntity<List<Paciente>> buscarPorIdMedico(int idMedico){
		List<Paciente> pacientes = pacienteDao.findByIdMedico(idMedico);
		if(pacientes.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(pacientes);
	}
	
	public ResponseEntity<List<Paciente>> buscarPorClinica(long numero){
		List<Paciente>pacientes = pacienteDao.findByNumeroClinica(numero);
		if(pacientes.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(pacientes);
	}
}
