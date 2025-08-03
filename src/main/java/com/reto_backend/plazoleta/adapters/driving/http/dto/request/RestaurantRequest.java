package com.reto_backend.plazoleta.adapters.driving.http.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

@AllArgsConstructor
@Getter
public class RestaurantRequest {
    @NotBlank(message = "El nombre no debe estar vacío")
    @Pattern(
            regexp = "^(?!\\d+$).+",
            message = "El nombre no puede contener solo números"
    )
    private final String name;

    @NotBlank(message = "DNI must not be empty")
    @Pattern(regexp = "^\\d{9,13}$", message = "nit can only contain numbers")
    private final String nit;
    private final String address;

    @NotBlank(message = "Phone number must not be empty")
    @Pattern(regexp = "^\\+?\\d{9,12}$", message = "Wrong phone format")
    private final String phoneNumber;

    @NotBlank(message = "El url logo no debe estar vacío")
    private final String logoUrl;

    @NotNull(message = "El ID de usuario no puede ser nulo")
    private final Long userId;
}
