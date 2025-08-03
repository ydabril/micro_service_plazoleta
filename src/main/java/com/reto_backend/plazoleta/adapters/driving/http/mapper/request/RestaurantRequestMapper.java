package com.reto_backend.plazoleta.adapters.driving.http.mapper.request;

import com.reto_backend.plazoleta.adapters.driving.http.dto.request.RestaurantRequest;
import com.reto_backend.plazoleta.domain.model.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RestaurantRequestMapper {
    @Mapping(target = "id", ignore = true)
    Restaurant toRestaurantModel(RestaurantRequest restaurantRequest);
}
