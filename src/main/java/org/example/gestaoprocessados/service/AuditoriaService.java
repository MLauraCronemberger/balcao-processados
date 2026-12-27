package org.example.gestaoprocessados.service;

import org.example.gestaoprocessados.mapper.AuditoriaMapper;
import org.example.gestaoprocessados.model.ProdutoResponse;
import org.example.gestaoprocessados.model.dto.AuditarProdutoRequest;
import org.example.gestaoprocessados.model.dto.AuditoriaResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AuditoriaService {

    private final AuditoriaMapper mapper;

    public AuditoriaService(AuditoriaMapper mapper) {
        this.mapper = mapper;
    }
    @Transactional(readOnly = true)
    public List<ProdutoResponse> listarProdutosFilial(Long idFilial) {
        return mapper.listarProdutosFilial(idFilial);
    }


}
