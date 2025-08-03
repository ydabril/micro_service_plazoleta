package com.reto_backend.plazoleta.adapters.driving.http.controller;


import com.reto_backend.plazoleta.adapters.driving.http.dto.request.RestaurantRequest;
import com.reto_backend.plazoleta.adapters.driving.http.mapper.request.RestaurantRequestMapper;
import com.reto_backend.plazoleta.domain.api.RestaurantServicePort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/restaurant")
@Validated
@RequiredArgsConstructor
public class RestaurantRestController {
    private final RestaurantRequestMapper restaurantRequestMapper;
    private final RestaurantServicePort restaurantServicePort;

    @PreAuthorize("hasRole('OWNER')")
    @PostMapping()
    public ResponseEntity<Void> createRestaurant(@Valid @RequestBody RestaurantRequest restaurantRequest) {
        restaurantServicePort.createRestaurant(restaurantRequestMapper.toRestaurantModel(restaurantRequest));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
