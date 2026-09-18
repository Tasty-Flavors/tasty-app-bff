package br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento;

import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.DadosDoEstabelecimentoFacadeIntegration;
import br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.model.request.DadosDoEstabelecimentoRequest;
import org.springframework.stereotype.Component;

import static br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.mapper.DadosDoEstabelecimentoMapper.mapToModelIntegration;

@Component
public class DadosDoEstabelecimentoFacade {
    private final DadosDoEstabelecimentoFacadeIntegration dadosDoEstabelecimentoFacadeIntegration;

    public DadosDoEstabelecimentoFacade(DadosDoEstabelecimentoFacadeIntegration dadosDoEstabelecimentoFacadeIntegration) {
        this.dadosDoEstabelecimentoFacadeIntegration = dadosDoEstabelecimentoFacadeIntegration;
    }

    public void atualizarDadosDoEstabelecimento(DadosDoEstabelecimentoRequest request) {
        dadosDoEstabelecimentoFacadeIntegration.atualizarDadosDoEstabelecimento(mapToModelIntegration(request));
    }

}
