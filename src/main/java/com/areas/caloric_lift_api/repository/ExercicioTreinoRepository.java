package com.areas.caloric_lift_api.repository;

import com.areas.caloric_lift_api.model.ExercicioTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExercicioTreinoRepository extends JpaRepository<ExercicioTreino, Long>
{
    
}
