package br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model;

import lombok.Builder;

@Builder
public record EnderecoModelIntegration(
        String cep,
        String rua,
        Integer numero,
        String complemento,
        String bairro,
        String cidade,
        String estado) {
}
