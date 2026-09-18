package br.com.tasty.restauranteservice.dashboard;

import br.com.tasty.restauranteservice.dashboard.response.RestauranteResponseIntegration;
import br.com.tasty.restauranteservice.dashboard.service.RestauranteService;
import org.springframework.stereotype.Component;

@Component
public class RestauranteFacadeIntegration {

    private final RestauranteService restauranteService;

    public RestauranteFacadeIntegration(RestauranteService restauranteService) {
        this.restauranteService = restauranteService;
    }

    public RestauranteResponseIntegration dashboard(Integer codigoUsuario) {
        return restauranteService.dashboard(codigoUsuario);
    }

}