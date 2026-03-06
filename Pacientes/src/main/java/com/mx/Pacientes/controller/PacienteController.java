package com.mx.Pacientes.controller;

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

import com.mx.Pacientes.dto.Respuesta;
import com.mx.Pacientes.entidad.Paciente;
import com.mx.Pacientes.service.PacienteServicio;

@RestController
@RequestMapping("pacientes")
public class PacienteController {
	@Autowired
	PacienteServicio servicio;
	
	@GetMapping("listar")
	public ResponseEntity<List<Paciente>> listar(){
		return servicio.listar();
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody Paciente paciente) {
		return servicio.guardar(paciente);
	}
	
	@PostMapping("editar")
	public Respuesta editar(@RequestBody Paciente paciente) {
		return servicio.editar(paciente);
	}
	
	@GetMapping("eliminar/{curp}")
	public Respuesta eliminar(@PathVariable("curp") String curp) {
		return servicio.eliminar(curp);
	}
	
	@GetMapping("buscarPorIdMedico/{idMedico}")
	public ResponseEntity<List<Paciente>> buscarPorMedicos(@PathVariable("idMedico")int idMedico){
		return servicio.buscarPorIdMedico(idMedico);
	}
	
	@GetMapping("buscarPorClinica/{numero}")
	public ResponseEntity<List<Paciente>> buscarporClinicas(@PathVariable("numero")long numero){
		return servicio.buscarPorClinica(numero);
	}
	
	@GetMapping("buscar/{curp}")
	public ResponseEntity<Paciente> buscar(@PathVariable("curp")String curp){
		return servicio.buscar(curp);
	}
}	
