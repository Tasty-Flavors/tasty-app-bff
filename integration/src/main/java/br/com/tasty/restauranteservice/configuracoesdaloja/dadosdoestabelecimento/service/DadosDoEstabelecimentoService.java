package br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.service;

import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.feign.DadosDoEstabelecimentoFeign;
import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.response.DadosDoEstabelecimentoRequestIntegration;
import org.springframework.stereotype.Service;

@Service
public class DadosDoEstabelecimentoService {
    private final DadosDoEstabelecimentoFeign dadosDoEstabelecimentoFeign;

    public DadosDoEstabelecimentoService(DadosDoEstabelecimentoFeign dadosDoEstabelecimentoFeign) {
        this.dadosDoEstabelecimentoFeign = dadosDoEstabelecimentoFeign;
    }

    public void atualizarDadosDoEstabelecimento(DadosDoEstabelecimentoRequestIntegration requestIntegration) {
        dadosDoEstabelecimentoFeign.atualizarDadosDoEstabelecimento(requestIntegration);
    }
}
