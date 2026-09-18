package br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.mapper;

import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.EnderecoModelIntegration;
import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.response.DadosDoEstabelecimentoRequestIntegration;
import br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.model.request.DadosDoEstabelecimentoRequest;
import br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.model.request.EnderecoRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DadosDoEstabelecimentoMapper {

    public static DadosDoEstabelecimentoRequestIntegration mapToModelIntegration(DadosDoEstabelecimentoRequest request){
        return DadosDoEstabelecimentoRequestIntegration.builder()
                .codigoUsuario(request.getCodigoUsuario())
                .nome(request.getNome())
                .descricao(request.getDescricao())
                .endereco(mapToEnderecoModelIntegration(request.getEndereco()))
                .build();
    }

    public static EnderecoModelIntegration mapToEnderecoModelIntegration(EnderecoRequest request) {
        return EnderecoModelIntegration.builder()
                .cep(request.getCep())
                .rua(request.getRua())
                .numero(request.getNumero())
                .complemento(request.getComplemento())
                .bairro(request.getBairro())
                .cidade(request.getCidade())
                .estado(request.getEstado())
                .build();
    }

}
