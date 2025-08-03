package com.reto_backend.plazoleta.infraestructure.configuration;

import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.adapter.RestaurantAdapter;
import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.mapper.RestaurantEntityMapper;
import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.repository.RestaurantRepository;
import com.reto_backend.plazoleta.domain.api.RestaurantServicePort;
import com.reto_backend.plazoleta.domain.api.user_case.RestaurantUserCase;
import com.reto_backend.plazoleta.domain.spi.RestaturantPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final RestaurantRepository restaurantRepository;
    private final RestaurantEntityMapper restaurantEntityMapper;

    @Bean
    public RestaturantPersistencePort restaturantPersistencePort() {
        return new RestaurantAdapter(restaurantRepository, restaurantEntityMapper);
    }

    @Bean
    public RestaurantServicePort restaurantServicePort() {
        return new RestaurantUserCase(restaturantPersistencePort());
    }
}