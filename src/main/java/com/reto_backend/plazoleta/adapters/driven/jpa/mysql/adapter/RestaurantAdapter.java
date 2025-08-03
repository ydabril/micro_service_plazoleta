package com.reto_backend.plazoleta.adapters.driven.jpa.mysql.adapter;

import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.mapper.RestaurantEntityMapper;
import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.repository.RestaurantRepository;
import com.reto_backend.plazoleta.domain.model.Restaurant;
import com.reto_backend.plazoleta.domain.spi.RestaturantPersistencePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RestaurantAdapter implements RestaturantPersistencePort {
    private final RestaurantRepository restaurantRepository;
    private final RestaurantEntityMapper restaurantEntityMapper;

    @Override
    public void saveRestaurant(Restaurant restaurant) {
        this.restaurantRepository.save(restaurantEntityMapper.toRestaurantEntity(restaurant));
    }
}
