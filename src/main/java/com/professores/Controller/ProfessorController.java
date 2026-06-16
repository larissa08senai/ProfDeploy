package com.professores.Controller; 

import java.util.List; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.DeleteMapping; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 
import com.professores.Entity.ProfessorEntity; 
import com.professores.Service.ProfessorService; 
import lombok.RequiredArgsConstructor; 

 
@RestController 
@RequestMapping("/professor") 
@RequiredArgsConstructor 

public class ProfessorController { 

	private final ProfessorService professorService; 

	@GetMapping 
	public List<ProfessorEntity> listar(){ 
		return professorService.listarTodosProf(); 
	} 

	@GetMapping("/{id}") 
	public ResponseEntity<ProfessorEntity> buscar (@PathVariable Long id){ 
		return professorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); 
	} 

	@PostMapping 
	public ProfessorEntity criar(@RequestBody ProfessorEntity professorEntity) { 

		return professorService.salvarProf(professorEntity); 

	} 
	

	@DeleteMapping("/{id}") 

	public ResponseEntity<Void> deletar (@PathVariable Long id){ 

		professorService.deletar(id); 

		return ResponseEntity.noContent().build(); 
	} 
} 
