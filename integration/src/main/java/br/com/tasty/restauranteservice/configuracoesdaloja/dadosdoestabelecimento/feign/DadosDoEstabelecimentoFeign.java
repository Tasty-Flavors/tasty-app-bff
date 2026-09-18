package br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.feign;

import br.com.tasty.restauranteservice.configuracoesdaloja.dadosdoestabelecimento.model.response.DadosDoEstabelecimentoRequestIntegration;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "${openFeign.tasty-api-service.name}", url = "${openFeign.tasty-api-service.url}")
public interface DadosDoEstabelecimentoFeign {
    @PutMapping("/tasty-api-service/v1/dados-estabelecimento/atualizar")
    void atualizarDadosDoEstabelecimento(@RequestBody DadosDoEstabelecimentoRequestIntegration request);
}
