package co.boleteriacentral.boleteria_api.dto;

import co.boleteriacentral.boleteria_api.model.Boleta;

import java.time.LocalDateTime;

public record BoletaResponse(
        String codigo,
        Long eventoId,
        String evento,
        String lugar,
        LocalDateTime fechaEvento,
        String correoComprador,
        LocalDateTime fechaCompra,
        boolean usada) {

    public static BoletaResponse desde(Boleta boleta) {
        return new BoletaResponse(boleta.getCodigo(), boleta.getEvento().getId(), boleta.getEvento().getNombre(),
                boleta.getEvento().getLugar(), boleta.getEvento().getFecha(), boleta.getCorreoComprador(),
                boleta.getFechaCompra(), boleta.isUsada());
    }
}
