package br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento;

import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.response.DadosDoEstabelecimentoRequestIntegration;
import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.service.DadosDoEstabelecimentoService;
import org.springframework.stereotype.Component;

@Component
public class DadosDoEstabelecimentoFacadeIntegration {
    private final DadosDoEstabelecimentoService dadosDoEstabelecimentoService;

    public DadosDoEstabelecimentoFacadeIntegration(DadosDoEstabelecimentoService dadosDoEstabelecimentoService) {
        this.dadosDoEstabelecimentoService = dadosDoEstabelecimentoService;
    }

    public void atualizarDadosDoEstabelecimento(DadosDoEstabelecimentoRequestIntegration requestIntegration) {
        dadosDoEstabelecimentoService.atualizarDadosDoEstabelecimento(requestIntegration);
    }
}
