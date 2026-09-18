package br.com.tasty.restauranteservice.dashboard.response;

import lombok.Builder;

@Builder
public record RestauranteResponseIntegration(
        Integer codigoUsuario,
        String nomeEstabelecimento,
        String email,
        String telefone,
        String cnpj,
        String role,
        Boolean ativo,
        String imagem,
        String descricao,
        EnderecoResponseIntegration endereco
) {
}