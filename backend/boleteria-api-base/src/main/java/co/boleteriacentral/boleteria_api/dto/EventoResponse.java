package co.boleteriacentral.boleteria_api.dto;

import co.boleteriacentral.boleteria_api.model.Evento;

import java.time.LocalDateTime;

public record EventoResponse(
        Long id,
        String nombre,
        String descripcion,
        String lugar,
        LocalDateTime fecha,
        int precio,
        int aforo,
        long disponibles) {

    public static EventoResponse desde(Evento evento, long vendidas) {
        return new EventoResponse(evento.getId(), evento.getNombre(), evento.getDescripcion(), evento.getLugar(),
                evento.getFecha(), evento.getPrecio(), evento.getAforo(), evento.getAforo() - vendidas);
    }
}
