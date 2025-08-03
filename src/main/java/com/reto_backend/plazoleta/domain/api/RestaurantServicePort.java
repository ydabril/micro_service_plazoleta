package com.reto_backend.plazoleta.domain.api;

import com.reto_backend.plazoleta.domain.model.Restaurant;

public interface RestaurantServicePort {
    void createRestaurant(Restaurant restaurant);
}
