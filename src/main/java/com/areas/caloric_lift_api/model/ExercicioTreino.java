package com.areas.caloric_lift_api.model;

import com.areas.caloric_lift_api.utils.TipoExercicio;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ExercicioTreino
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeExercicio;
    
    @Enumerated(EnumType.STRING)
    private TipoExercicio tipo;
    
    private Integer series;
    private Integer repeticoes;
    private double cargaKg;
    
    @ManyToOne
    @JoinColumn(name = "treino_id")
    @JsonIgnore
    private Treino treino;

    public ExercicioTreino(Long id, String nomeExercicio, TipoExercicio tipo, Integer series, Integer repeticoes, double cargaKg, Treino treino)
    {
        this.id = id;
        this.nomeExercicio = nomeExercicio;
        this.tipo = tipo;
        this.series = series;
        this.repeticoes = repeticoes;
        this.cargaKg = cargaKg;
        this.treino = treino;
    }

    public ExercicioTreino()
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
     * @return the nomeExercicio
     */
    public String getNomeExercicio()
    {
        return nomeExercicio;
    }

    /**
     * @param nomeExercicio the nomeExercicio to set
     */
    public void setNomeExercicio(String nomeExercicio)
    {
        this.nomeExercicio = nomeExercicio;
    }

    /**
     * @return the tipo
     */
    public TipoExercicio getTipo()
    {
        return tipo;
    }

    /**
     * @param tipo the tipo to set
     */
    public void setTipo(TipoExercicio tipo)
    {
        this.tipo = tipo;
    }

    /**
     * @return the series
     */
    public Integer getSeries()
    {
        return series;
    }

    /**
     * @param series the series to set
     */
    public void setSeries(Integer series)
    {
        this.series = series;
    }

    /**
     * @return the repeticoes
     */
    public Integer getRepeticoes()
    {
        return repeticoes;
    }

    /**
     * @param repeticoes the repeticoes to set
     */
    public void setRepeticoes(Integer repeticoes)
    {
        this.repeticoes = repeticoes;
    }

    /**
     * @return the cargaKg
     */
    public double getCargaKg()
    {
        return cargaKg;
    }

    /**
     * @param cargaKg the cargaKg to set
     */
    public void setCargaKg(double cargaKg)
    {
        this.cargaKg = cargaKg;
    }

    /**
     * @return the treino
     */
    public Treino getTreino()
    {
        return treino;
    }

    /**
     * @param treino the treino to set
     */
    public void setTreino(Treino treino)
    {
        this.treino = treino;
    }
    
    
}
