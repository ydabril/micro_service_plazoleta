package com.reto_backend.plazoleta.adapters.driven.jpa.mysql.mapper;

import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.entity.RestaurantEntity;
import com.reto_backend.plazoleta.domain.model.Restaurant;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RestaurantEntityMapper {
    RestaurantEntity toRestaurantEntity(Restaurant restaurant);
}
