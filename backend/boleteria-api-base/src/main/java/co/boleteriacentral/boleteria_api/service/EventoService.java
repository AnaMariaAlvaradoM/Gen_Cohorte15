package co.boleteriacentral.boleteria_api.service;

import co.boleteriacentral.boleteria_api.dto.EventoRequest;
import co.boleteriacentral.boleteria_api.exception.RecursoNoEncontradoException;
import co.boleteriacentral.boleteria_api.exception.ReglaDeNegocioException;
import co.boleteriacentral.boleteria_api.model.Evento;
import co.boleteriacentral.boleteria_api.repository.BoletaRepository;
import co.boleteriacentral.boleteria_api.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final BoletaRepository boletaRepository;

    public EventoService(EventoRepository eventoRepository, BoletaRepository boletaRepository) {
        this.eventoRepository = eventoRepository;
        this.boletaRepository = boletaRepository;
    }

    public List<Evento> listar() {
        return eventoRepository.findAllByOrderByFechaAsc();
    }

    public Evento buscarPorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el evento con id " + id));
    }

    public long boletasVendidas(Long eventoId) {
        return boletaRepository.countByEventoId(eventoId);
    }

    public Evento crear(EventoRequest request) {
        Evento evento = new Evento();
        request.aplicarA(evento);
        return eventoRepository.save(evento);
    }

    public Evento actualizar(Long id, EventoRequest request) {
        Evento evento = buscarPorId(id);
        if (request.aforo() < boletasVendidas(id)) {
            throw new ReglaDeNegocioException("El aforo no puede ser menor que las boletas ya vendidas");
        }
        request.aplicarA(evento);
        return eventoRepository.save(evento);
    }

    public void eliminar(Long id) {
        Evento evento = buscarPorId(id);
        if (boletasVendidas(id) > 0) {
            throw new ReglaDeNegocioException("No se puede eliminar un evento que ya tiene boletas vendidas");
        }
        eventoRepository.delete(evento);
    }
}
