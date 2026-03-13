package com.exemplo.alunos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Aluno {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @NotBlank(message = "O nome é obrigatório")
 private String nome;

 @NotBlank(message = "O email é obrigatório")
 @Email(message = "Email inválido")
 private String email;

 @NotBlank(message = "O curso é obrigatório")
 private String curso;

 @NotNull(message = "A idade é obrigatória")
 @Min(value = 1, message = "Idade inválida")
 private Integer idade;

 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }

 public String getNome() { return nome; }
 public void setNome(String nome) { this.nome = nome; }

 public String getEmail() { return email; }
 public void setEmail(String email) { this.email = email; }

 public String getCurso() { return curso; }
 public void setCurso(String curso) { this.curso = curso; }

 public Integer getIdade() { return idade; }
 public void setIdade(Integer idade) { this.idade = idade; }
}