package co.boleteriacentral.boleteria_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompraRequest(
        @NotNull(message = "El evento es obligatorio")
        Long eventoId,

        @NotBlank(message = "El correo del comprador es obligatorio")
        @Email(message = "El correo no tiene un formato válido")
        String correoComprador) {
}
