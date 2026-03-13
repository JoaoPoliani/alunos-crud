
package com.exemplo.alunos.controller;

import com.exemplo.alunos.model.Aluno;
import com.exemplo.alunos.service.AlunoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

 private final AlunoService service;

 public AlunoController(AlunoService service) {
  this.service = service;
 }

 @GetMapping
 public String listar(Model model) {
  model.addAttribute("alunos", service.listarTodos());
  return "alunos/lista";
 }

 @GetMapping("/novo")
 public String novo(Model model) {
  model.addAttribute("aluno", new Aluno());
  return "alunos/formulario";
 }

 @PostMapping("/salvar")
 public String salvar(@Valid @ModelAttribute Aluno aluno,
                      BindingResult result,
                      Model model) {

  if(result.hasErrors()){
   model.addAttribute("aluno", aluno);
   return "alunos/formulario";
  }

  service.salvar(aluno);

  return "redirect:/alunos";
 }

 @GetMapping("/editar/{id}")
 public String editar(@PathVariable Long id, Model model) {
  model.addAttribute("aluno", service.buscarPorId(id));
  return "alunos/formulario";
 }

 @GetMapping("/deletar/{id}")
 public String deletar(@PathVariable Long id) {
  service.deletar(id);
  return "redirect:/alunos";
 }
}
