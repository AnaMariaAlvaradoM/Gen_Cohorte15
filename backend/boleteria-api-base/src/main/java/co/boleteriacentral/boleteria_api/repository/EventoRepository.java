package co.boleteriacentral.boleteria_api.repository;

import co.boleteriacentral.boleteria_api.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findAllByOrderByFechaAsc();
}
