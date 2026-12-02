package com.areas.caloric_lift_api.controller;

import com.areas.caloric_lift_api.model.ExercicioTreino;
import com.areas.caloric_lift_api.service.ProgressaoService;
import com.areas.caloric_lift_api.service.TreinoService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/exercicios/{exercicioTreinoId}/progressao")
public class ProgressaoController
{

    private final ProgressaoService progressaoService;
    private final TreinoService treinoService;

    @Autowired
    public ProgressaoController(ProgressaoService progressaoService, TreinoService treinoService)
    {
        this.progressaoService = progressaoService;
        this.treinoService = treinoService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> sugerirProgressao(
            @PathVariable Long exercicioTreinoId,
            @RequestParam int repeticoesAlvo)
    {

        ExercicioTreino ultimoRegistro = treinoService.buscarExercicio(exercicioTreinoId);
        double cargaSugerida = progressaoService.sugerirProximaCarga(ultimoRegistro, repeticoesAlvo);

        return ResponseEntity.ok(Map.of(
                "exercicio", ultimoRegistro.getNomeExercicio(),
                "cargaAnterior", ultimoRegistro.getCargaKg(),
                "cargaSugerida", cargaSugerida
        ));
    }
}
