package co.taquilla.taquilla_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CompraRequest(
        @NotNull(message = "El evento es obligatorio") Long eventoId,
        @Min(value = 1, message = "Debes comprar al menos una boleta") int cantidad) {
}
