
package com.areas.caloric_lift_api.repository;

import com.areas.caloric_lift_api.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long>
{
    
}
