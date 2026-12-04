package co.boleteriacentral.boleteria_api.dto;

import co.boleteriacentral.boleteria_api.model.Evento;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record EventoRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre no puede pasar de 80 caracteres")
        String nombre,

        @Size(max = 500, message = "La descripción no puede pasar de 500 caracteres")
        String descripcion,

        @NotBlank(message = "El lugar es obligatorio")
        String lugar,

        @NotNull(message = "La fecha es obligatoria")
        @Future(message = "La fecha debe ser futura")
        LocalDateTime fecha,

        @PositiveOrZero(message = "El precio no puede ser negativo")
        int precio,

        @Positive(message = "El aforo debe ser mayor que cero")
        int aforo) {

    public void aplicarA(Evento evento) {
        evento.setNombre(nombre);
        evento.setDescripcion(descripcion);
        evento.setLugar(lugar);
        evento.setFecha(fecha);
        evento.setPrecio(precio);
        evento.setAforo(aforo);
    }
}
