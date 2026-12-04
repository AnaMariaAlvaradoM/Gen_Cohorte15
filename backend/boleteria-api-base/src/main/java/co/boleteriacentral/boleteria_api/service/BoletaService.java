package co.boleteriacentral.boleteria_api.service;

import co.boleteriacentral.boleteria_api.dto.CompraRequest;
import co.boleteriacentral.boleteria_api.exception.RecursoNoEncontradoException;
import co.boleteriacentral.boleteria_api.exception.ReglaDeNegocioException;
import co.boleteriacentral.boleteria_api.model.Boleta;
import co.boleteriacentral.boleteria_api.model.Evento;
import co.boleteriacentral.boleteria_api.repository.BoletaRepository;
import co.boleteriacentral.boleteria_api.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final EventoRepository eventoRepository;

    public BoletaService(BoletaRepository boletaRepository, EventoRepository eventoRepository) {
        this.boletaRepository = boletaRepository;
        this.eventoRepository = eventoRepository;
    }

    public Boleta comprar(CompraRequest request) {
        Evento evento = eventoRepository.findById(request.eventoId())
                .orElseThrow(() -> new ReglaDeNegocioException("No existe el evento con id " + request.eventoId()));
        if (evento.getFecha().isBefore(LocalDateTime.now())) {
            throw new ReglaDeNegocioException("El evento " + evento.getNombre() + " ya pasó");
        }
        if (boletaRepository.countByEventoId(evento.getId()) >= evento.getAforo()) {
            throw new ReglaDeNegocioException("No quedan boletas para " + evento.getNombre());
        }
        Boleta boleta = new Boleta();
        boleta.setCodigo(UUID.randomUUID().toString());
        boleta.setEvento(evento);
        boleta.setCorreoComprador(request.correoComprador());
        boleta.setFechaCompra(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        return boletaRepository.save(boleta);
    }

    public List<Boleta> boletasDe(String correo) {
        return boletaRepository.findByCorreoCompradorOrderByFechaCompraDesc(correo);
    }

    public Boleta validar(String codigo) {
        Boleta boleta = boletaRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la boleta con código " + codigo));
        if (boleta.isUsada()) {
            throw new ReglaDeNegocioException("La boleta " + codigo + " ya se usó");
        }
        boleta.setUsada(true);
        return boletaRepository.save(boleta);
    }
}
