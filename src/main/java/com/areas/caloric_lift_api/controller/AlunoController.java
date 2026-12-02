package com.areas.caloric_lift_api.controller;

import com.areas.caloric_lift_api.model.Aluno;
import com.areas.caloric_lift_api.service.AlunoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alunos")
public class AlunoController
{

    private final AlunoService alunoService;

    @Autowired
    public AlunoController(AlunoService alunoService)
    {
        this.alunoService = alunoService;
    }
    
    @PostMapping
    public ResponseEntity<Aluno> cadastrar(@RequestBody Aluno aluno)
    {
        Aluno alunoCadastrado = alunoService.cadastrar(aluno);
        return ResponseEntity.ok(alunoCadastrado);
    }
    
    @GetMapping
    public List<Aluno> ListarAlunos()
    {
        return alunoService.listarAlunos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Aluno> BuscarId(@PathVariable Long id)
    {
        return ResponseEntity.ok(alunoService.buscarId(id));
    }

}
