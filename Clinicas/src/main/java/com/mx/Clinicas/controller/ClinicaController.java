
package com.mx.Clinicas.controller;

import java.util.HashMap;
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

import com.mx.Clinicas.dto.MedicalModel;
import com.mx.Clinicas.dto.PacienteModel;
import com.mx.Clinicas.dto.Respuesta;
import com.mx.Clinicas.entidad.Clinica;
import com.mx.Clinicas.service.ClinicaService;

@RestController
@RequestMapping("clinica")
@CrossOrigin
public class ClinicaController {
	@Autowired
	ClinicaService servicio;
	
	@GetMapping("listar")
	public ResponseEntity<List<Clinica>>listar(){
		return servicio.listar();
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody Clinica clinica) {
		return servicio.guardar(clinica);
	}
	
	@PostMapping("editar")
	public Respuesta editar(@RequestBody Clinica clinica) {
		return servicio.editar(clinica);
	}
	
	@GetMapping("eliminar/{numero}")
	public Respuesta eliminar(@PathVariable("numero") long numero) {
		return servicio.eliminar(numero);
	}
	
	@GetMapping("buscar/{numero}")
	public  ResponseEntity<Clinica> buscar(@PathVariable("numero") long numero){
		return servicio.buscar(numero);
	}
	
	@GetMapping("buscarPacientes/{numero}")
	public ResponseEntity<List<PacienteModel>> buscarPacientes(@PathVariable("numero")long numero){
		return servicio.buscaPacientes(numero);
	}
	
	@GetMapping("buscarMedicos/{numero}")
	public ResponseEntity<List<MedicalModel>> buscarMedicos(@PathVariable("numero") long numero){
		return servicio.buscarMedicos(numero);
	}
	
	@GetMapping("buscarTodo/{numero}")
	public ResponseEntity<HashMap<String,Object>>buscarTodo(@PathVariable("numero") long numero){
		return servicio.buscatTodo(numero);
	}
}
