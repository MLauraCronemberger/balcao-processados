package org.example.gestaoprocessados.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ProdutoResponse {
    private Long idProduto;
    private String nomeProduto;
    private Long codigoProduto;
    private String codigoBarras;
//    private Integer sku;
    private Integer quantidadeIdeal;
    private Integer quantidadeMaximaPedido;
    private String unidadeProducao;
    private String statusProduto;
    private Integer quantidadeSolicitada;
    private LocalDateTime dataPedido;
}

