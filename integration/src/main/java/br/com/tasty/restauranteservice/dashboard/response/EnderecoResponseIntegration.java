package br.com.tasty.restauranteservice.dashboard.response;

import lombok.Builder;

@Builder
public record EnderecoResponseIntegration(
        String cep,
        String rua,
        Integer numero,
        String complemento,
        String bairro,
        String cidade,
        String estado
) {
}