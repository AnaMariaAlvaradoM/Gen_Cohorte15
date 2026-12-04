package co.boleteriacentral.boleteria_api.repository;

import co.boleteriacentral.boleteria_api.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BoletaRepository extends JpaRepository<Boleta, Long> {

    long countByEventoId(Long eventoId);

    List<Boleta> findByCorreoCompradorOrderByFechaCompraDesc(String correoComprador);

    Optional<Boleta> findByCodigo(String codigo);
}
