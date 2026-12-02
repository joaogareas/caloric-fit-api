package com.areas.caloric_lift_api.repository;

import com.areas.caloric_lift_api.model.Treino;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long>
{
    List<Treino> findByAlunoId(Long alunoId);
}
