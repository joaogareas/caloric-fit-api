package com.areas.caloric_lift_api.service;

import com.areas.caloric_lift_api.model.Aluno;
import com.areas.caloric_lift_api.model.ExercicioTreino;
import com.areas.caloric_lift_api.model.Treino;
import com.areas.caloric_lift_api.repository.ExercicioTreinoRepository;
import com.areas.caloric_lift_api.repository.TreinoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TreinoService
{

    private final TreinoRepository treinoRepository;
    private final ExercicioTreinoRepository exercicioTreinoRepository;
    private final AlunoService alunoService;

    public TreinoService(TreinoRepository treinoRepository, ExercicioTreinoRepository exercicioTreinoRepository, AlunoService alunoService)
    {
        this.treinoRepository = treinoRepository;
        this.exercicioTreinoRepository = exercicioTreinoRepository;
        this.alunoService = alunoService;
    }

    public Treino registrar(Long alunoId, Treino treino)
    {
        Aluno aluno = alunoService.buscarId(alunoId);
        treino.setAluno(aluno);

        for (ExercicioTreino exercicio : treino.getExercicios())
        {
            exercicio.setTreino(treino);
        }

        return treinoRepository.save(treino);
    }
    
    public List<Treino> listarPorAluno(Long alunoId)
    {
        return treinoRepository.findByAlunoId(alunoId);
    }
    
    public ExercicioTreino buscarExercicio(Long exercicioTreinoId)
    {
        return exercicioTreinoRepository.findById(exercicioTreinoId).orElseThrow(() -> new RuntimeException("Exercício não encontrado com ID" + exercicioTreinoId));
    }

}
