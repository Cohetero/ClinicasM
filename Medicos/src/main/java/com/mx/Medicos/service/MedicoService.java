package com.mx.Medicos.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.Medicos.dao.MedicoDao;
import com.mx.Medicos.dto.PacienteModel;
import com.mx.Medicos.dto.Respuesta;
import com.mx.Medicos.entidad.Medico;

@Service
public class MedicoService {
	private MedicoDao medicoDao;
	private RestTemplate restTemplate;
	
	public MedicoService (MedicoDao medicoDao, RestTemplate restTemplate) {
		this.medicoDao = medicoDao;
		this.restTemplate = restTemplate;
	}
	
	public ResponseEntity<List<Medico>> listar(){
		if(medicoDao.findAll().isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(medicoDao.findAll());
	}
	
	public Respuesta guardar(Medico medico) {
		Respuesta rs = new Respuesta();
		if(medicoDao.existsById(medico.getIdMedico())) {
			rs.setMensaje("El medico no se agrego por que ya existe su id");
			rs.setSuccess(false);
			rs.setObj(medico.getIdMedico());
			return rs;
		}
		for(Medico m : medicoDao.findAll()) {
			if(medico.getNombre().equalsIgnoreCase(m.getNombre()) &&
				medico.getApellido().equalsIgnoreCase(m.getApellido())) {
				rs.setMensaje("El medico no se agrego porque su nombre y apellido ya existen");
				rs.setSuccess(false);
				rs.setObj(m);
				return rs;
			}
		}
		medicoDao.save(medico);
		rs.setMensaje("El medico ha sifo agregado");
		rs.setSuccess(true);
		rs.setObj(medico);
		return rs;
	}
	
	public Respuesta editar(Medico medico) {
		Respuesta rs = new Respuesta();
		if(medicoDao.existsById(medico.getIdMedico())) {
			for(Medico m: medicoDao.findAll()) {
				if(medico.getIdMedico() != m.getIdMedico()) {
					if(medico.getNombre().equalsIgnoreCase(m.getNombre()) &&
						medico.getApellido().equalsIgnoreCase(m.getApellido())) {
						rs.setMensaje("El medico no se edito porque ese nombre y apellido ya existen");
						rs.setSuccess(false);
						rs.setObj(m);
						return rs;
					}
				}
			}
			medicoDao.save(medico);
			rs.setMensaje("El medico ha sido editado");
			rs.setSuccess(true);
			rs.setObj(medico);
			return rs;
		}
		rs.setMensaje("El medico que tratas de editar no existe");
		rs.setSuccess(false);
		rs.setObj(medico);
		return rs;
	}
	
	public Respuesta eliminar(int idMedico) {
		Respuesta rs = new Respuesta();
		if(medicoDao.existsById(idMedico)) {
			List<PacienteModel> pacientes = restTemplate.getForObject("http://localhost:9001/pacientes/buscarPorIdMedico/"+idMedico, List.class);
			if(pacientes == null) {
				Medico medico = new Medico();
				medico.setIdMedico(idMedico);
				rs.setObj(medicoDao.findById(idMedico));
				medicoDao.delete(medico);
				rs.setMensaje("El medico ha sido eliminado");
				rs.setSuccess(true);
				return rs;
			}
			rs.setMensaje("El medico no se puede eliminar por que tiene pacientes");
			rs.setSuccess(false);
			rs.setObj(pacientes);
			return rs;
		}
		rs.setMensaje("El medico que tratas de eliminar no existe");
		rs.setObj(idMedico);
		rs.setSuccess(false);
		return rs;
	}
	
	public ResponseEntity<Medico>buscar(int idMedico){
		Medico medico = medicoDao.findById(idMedico).orElse(null);
		if(medico == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(medico);
	}
	
	public ResponseEntity<List<Medico>> buscarPorClinica(long numero){
		List<Medico> medicos = medicoDao.findByNumeroClinica(numero);
		if(medicos.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(medicos);
	}
	
	public ResponseEntity<List<PacienteModel>> buscarPacientes(int id){
		List<PacienteModel>pacientes = restTemplate.getForObject("http://localhost:9001/pacientes/buscarPorIdMedico/"+id, List.class);
		if(pacientes == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(pacientes);
	}
}
