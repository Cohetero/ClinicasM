package com.mx.Medicos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Medicos.dto.PacienteModel;
import com.mx.Medicos.dto.Respuesta;
import com.mx.Medicos.entidad.Medico;
import com.mx.Medicos.service.MedicoService;

@RestController
@RequestMapping("medicos")
@CrossOrigin
public class MedicoController {
	@Autowired
	MedicoService service;
	
	@GetMapping("listar")
	public ResponseEntity<List<Medico>>listar(){
		return service.listar();
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody Medico medico) {
		return service.guardar(medico);
	}
	
	@PostMapping("editar")
	public Respuesta editar(@RequestBody Medico medico) {
		return service.editar(medico);
	}
	
	@GetMapping("eliminar/{id}")
	public Respuesta eliminar(@PathVariable("id") int id) {
		return service.eliminar(id);
	}
	
	@GetMapping("buscar/{id}")
	public ResponseEntity<Medico> buscar(@PathVariable("id") int id){
		return service.buscar(id);
	}
	
	@GetMapping("buscarPorClinica/{numero}")
	public ResponseEntity<List<Medico>> buscarPorClinica(@PathVariable("numero") long numero){
		return service.buscarPorClinica(numero);
	}
	
	@GetMapping("buscarPacientes/{id}")
	public ResponseEntity<List<PacienteModel>> buscarPacientes(@PathVariable("id") int id){
		return service.buscarPacientes(id);
	}
}
