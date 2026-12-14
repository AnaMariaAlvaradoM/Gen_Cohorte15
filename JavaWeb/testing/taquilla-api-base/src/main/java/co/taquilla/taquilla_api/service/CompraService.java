package co.taquilla.taquilla_api.service;

import co.taquilla.taquilla_api.dto.CompraRequest;
import co.taquilla.taquilla_api.dto.CompraResponse;
import co.taquilla.taquilla_api.exception.RecursoNoEncontradoException;
import co.taquilla.taquilla_api.exception.ReglaDeNegocioException;
import co.taquilla.taquilla_api.model.Evento;
import co.taquilla.taquilla_api.pagos.PasarelaPago;
import co.taquilla.taquilla_api.repository.EventoRepository;
import org.springframework.stereotype.Service;

@Service
public class CompraService {

    private static final int MAXIMO_POR_COMPRA = 6;

    private final EventoRepository eventoRepository;
    private final PasarelaPago pasarelaPago;

    public CompraService(EventoRepository eventoRepository, PasarelaPago pasarelaPago) {
        this.eventoRepository = eventoRepository;
        this.pasarelaPago = pasarelaPago;
    }

    public CompraResponse comprar(CompraRequest request) {
        if (request.cantidad() > MAXIMO_POR_COMPRA) {
            throw new ReglaDeNegocioException("Máximo " + MAXIMO_POR_COMPRA + " boletas por compra");
        }
        Evento evento = eventoRepository.findById(request.eventoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el evento con id " + request.eventoId()));
        if (request.cantidad() > evento.cuposDisponibles()) {
            throw new ReglaDeNegocioException("Solo quedan " + evento.cuposDisponibles() + " boletas para " + evento.getNombre());
        }
        int total = evento.calcularTotal(request.cantidad());
        if (!pasarelaPago.cobrar(total)) {
            throw new ReglaDeNegocioException("El pago fue rechazado");
        }
        evento.registrarVenta(request.cantidad());
        eventoRepository.save(evento);
        return new CompraResponse(evento.getId(), evento.getNombre(), request.cantidad(), total);
    }
}
