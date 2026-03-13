
package com.exemplo.alunos.service;

import com.exemplo.alunos.model.Aluno;
import com.exemplo.alunos.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

 private final AlunoRepository repository;

 public AlunoService(AlunoRepository repository) {
  this.repository = repository;
 }

 public List<Aluno> listarTodos() {
  return repository.findAll();
 }

 public Aluno salvar(Aluno aluno) {
  return repository.save(aluno);
 }

 public Aluno buscarPorId(Long id) {
  return repository.findById(id).orElse(null);
 }

 public void deletar(Long id) {
  repository.deleteById(id);
 }
}
