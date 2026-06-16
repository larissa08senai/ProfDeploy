package com.professores.Entity; 

import jakarta.persistence.Column; 

import jakarta.persistence.Entity; 

import jakarta.persistence.GeneratedValue; 

import jakarta.persistence.GenerationType; 

import jakarta.persistence.Id; 

import jakarta.persistence.Table;
import lombok.Data; 

 
 

@Entity 
@Data
@Table(name="tb_professor") 

public class ProfessorEntity { 

	@Id 

	@GeneratedValue(strategy = GenerationType.IDENTITY) 

	private Long id; 

	@Column(nullable = false) 
	private String nome; 

	@Column 
	private String disciplina; 	

} 

 


 
