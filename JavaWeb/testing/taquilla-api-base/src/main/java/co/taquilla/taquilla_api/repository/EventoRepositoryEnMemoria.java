package co.taquilla.taquilla_api.repository;

import co.taquilla.taquilla_api.model.Evento;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class EventoRepositoryEnMemoria implements EventoRepository {

    private final Map<Long, Evento> eventos = new HashMap<>();

    public EventoRepositoryEnMemoria() {
        save(new Evento(1L, "Concierto Andino", 100000, 500, 0));
        save(new Evento(2L, "Stand-up Comedy Night", 60000, 120, 118));
        save(new Evento(3L, "Festival de Jazz", 250000, 300, 0));
    }

    @Override
    public Optional<Evento> findById(Long id) {
        return Optional.ofNullable(eventos.get(id));
    }

    @Override
    public Evento save(Evento evento) {
        eventos.put(evento.getId(), evento);
        return evento;
    }
}
