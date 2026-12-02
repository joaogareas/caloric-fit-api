package com.areas.caloric_lift_api.service;

import java.util.List;
import com.areas.caloric_lift_api.model.Aluno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.areas.caloric_lift_api.repository.AlunoRepository;

@Service
public class AlunoService
{
    private final AlunoRepository alunoRepository;
    
    @Autowired
    public AlunoService(AlunoRepository alunoRepository)
    {
        this.alunoRepository = alunoRepository;
    }
    public Aluno cadastrar(Aluno aluno)
    {
        return alunoRepository.save(aluno);
    }
    public List<Aluno> listarAlunos()
    {
        return alunoRepository.findAll();
    }
    public Aluno buscarId(Long id)
    {
        return alunoRepository.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrado "+id));
    }
}
