package com.reto_backend.plazoleta.adapters.driven.jpa.mysql.repository;

import com.reto_backend.plazoleta.adapters.driven.jpa.mysql.entity.RestaurantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<RestaurantEntity, Long> {
}
