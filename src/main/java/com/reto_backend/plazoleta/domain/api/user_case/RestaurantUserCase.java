package com.reto_backend.plazoleta.domain.api.user_case;

import com.reto_backend.plazoleta.domain.api.RestaurantServicePort;
import com.reto_backend.plazoleta.domain.model.Restaurant;
import com.reto_backend.plazoleta.domain.spi.RestaturantPersistencePort;

public class RestaurantUserCase implements RestaurantServicePort {
    private RestaturantPersistencePort restaturantPersistencePort;

    public  RestaurantUserCase(RestaturantPersistencePort restaturantPersistencePort) {
        this.restaturantPersistencePort = restaturantPersistencePort;
    }

    @Override
    public void createRestaurant(Restaurant restaurant) {
        this.restaturantPersistencePort.saveRestaurant(restaurant);
    }
}
