
package com.areas.caloric_lift_api.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Treino
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private LocalDate data;
    
    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
    
    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExercicioTreino> exercicios = new ArrayList<>();

    public Treino(Long id, String nome, LocalDate data, Aluno aluno)
    {
        this.id = id;
        this.nome = nome;
        this.data = data;
        this.aluno = aluno;
    }
    
    public Treino()
    {
        
    }
    
    /**
     * @return the id
     */
    public Long getId()
    {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Long id)
    {
        this.id = id;
    }

    /**
     * @return the nome
     */
    public String getNome()
    {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome)
    {
        this.nome = nome;
    }

    /**
     * @return the data
     */
    public LocalDate getData()
    {
        return data;
    }

    /**
     * @param data the data to set
     */
    public void setData(LocalDate data)
    {
        this.data = data;
    }

    /**
     * @return the aluno
     */
    public Aluno getAluno()
    {
        return aluno;
    }

    /**
     * @param aluno the aluno to set
     */
    public void setAluno(Aluno aluno)
    {
        this.aluno = aluno;
    }

    /**
     * @return the exercicios
     */
    public List<ExercicioTreino> getExercicios()
    {
        return exercicios;
    }

    /**
     * @param exercicios the exercicios to set
     */
    public void setExercicios(List<ExercicioTreino> exercicios)
    {
        this.exercicios = exercicios;
    }
    
    
}
