package org.example.gestaoprocessados.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.gestaoprocessados.model.ProdutoResponse;

import java.util.List;

@Mapper
public interface AuditoriaMapper {
    List<ProdutoResponse> listarProdutosFilial(@Param("idFilial") Long idFilial);
}
