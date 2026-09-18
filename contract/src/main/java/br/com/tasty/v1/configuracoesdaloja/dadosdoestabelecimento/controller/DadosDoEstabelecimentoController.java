package br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.controller;

import br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.DadosDoEstabelecimentoFacade;
import br.com.tasty.v1.configuracoesdaloja.dadosdoestabelecimento.model.request.DadosDoEstabelecimentoRequest;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/dados-estabelecimento")
@SecurityRequirement(name = "BearerAuth")
public class DadosDoEstabelecimentoController {

    private final DadosDoEstabelecimentoFacade dadosDoEstabelecimentoFacade;

    public DadosDoEstabelecimentoController(DadosDoEstabelecimentoFacade dadosDoEstabelecimentoFacade) {
        this.dadosDoEstabelecimentoFacade = dadosDoEstabelecimentoFacade;
    }

    @PutMapping("/atualizar")
    @ResponseStatus(HttpStatus.OK)
    public void atualizarDadosDoEstabelecimento(@RequestAttribute("sub") Integer codigoUsuario,
                                                @RequestBody DadosDoEstabelecimentoRequest request) {
        dadosDoEstabelecimentoFacade.atualizarDadosDoEstabelecimento(request.mapToRequest(codigoUsuario));
    }
}
