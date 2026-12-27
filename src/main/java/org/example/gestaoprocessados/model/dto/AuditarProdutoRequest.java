package org.example.gestaoprocessados.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuditarProdutoRequest {
    private Long idFilial;
    private Long idProduto;
    private Integer quantidadeDisponivel;
    private Integer quantidadeSolicitada;
}
