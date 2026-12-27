package org.example.gestaoprocessados.controller;


import org.example.gestaoprocessados.model.ProdutoResponse;
import org.example.gestaoprocessados.service.AuditoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/auditoria")
public class GestaoProcessadosController {

    private final AuditoriaService auditoriaService;

    public GestaoProcessadosController(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }
    @GetMapping("/produtos/{idFilial}")
    public ResponseEntity<List<ProdutoResponse>> listarProdutosFilial(@PathVariable Long idFilial) {

        return ResponseEntity.ok(auditoriaService.listarProdutosFilial(idFilial)
        );
    }
}
