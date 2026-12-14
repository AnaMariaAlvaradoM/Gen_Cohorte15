package co.taquilla.taquilla_api.repository;

import co.taquilla.taquilla_api.model.Evento;

import java.util.Optional;

public interface EventoRepository {

    Optional<Evento> findById(Long id);

    Evento save(Evento evento);
}
