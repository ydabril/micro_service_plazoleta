package com.reto_backend.plazoleta.domain.spi;

import com.reto_backend.plazoleta.domain.model.Restaurant;

public interface RestaturantPersistencePort {
    void saveRestaurant(Restaurant restaurant);
}
