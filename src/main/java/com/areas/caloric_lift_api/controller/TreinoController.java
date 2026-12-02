package com.areas.caloric_lift_api.controller;

import com.areas.caloric_lift_api.model.Treino;
import com.areas.caloric_lift_api.service.TreinoService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/aluno/{alunoId}/treinos")
public class TreinoController
{
    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService)
    {
        this.treinoService = treinoService;
    }
    
    @PostMapping
    public ResponseEntity<Treino> registrar(@PathVariable Long alunoId, @RequestBody Treino treino)
    {
        return ResponseEntity.status(201).body(treinoService.registrar(alunoId, treino));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<List<Treino>> listarPorAluno(@PathVariable Long id)
    {
        return ResponseEntity.ok(treinoService.listarPorAluno(id));
    }
}
