package com.areas.caloric_lift_api.service;

import com.areas.caloric_lift_api.model.ExercicioTreino;
import org.springframework.stereotype.Service;

@Service
public class ProgressaoService
{

    private static final double PERCENTUAL_AUMENTO = 0.05; // 5% de aumento

    public double sugerirProximaCarga(ExercicioTreino ultimoRegistro, int repeticoesAlvo)
    {
        boolean antigiuMeta = ultimoRegistro.getRepeticoes() >= repeticoesAlvo;

        if (!antigiuMeta)
        {
            return ultimoRegistro.getCargaKg(); // Retorna a mesma carga se não atingiu a meta
        }

        double novaCarga = ultimoRegistro.getCargaKg() * (1 + PERCENTUAL_AUMENTO);
        return arredondarParaMultiploDe(novaCarga, 0.25);
    }

    private double arredondarParaMultiploDe(double valor, double multiplo)
    {
        return Math.round(valor * multiplo) / multiplo;
    }
}
