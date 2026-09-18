package br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.response;

import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.EnderecoModelIntegration;
import lombok.Builder;

@Builder
public record DadosDoEstabelecimentoRequestIntegration(
        Integer codigoUsuario,
        String nome,
        String descricao,
        EnderecoModelIntegration endereco
) {
}
