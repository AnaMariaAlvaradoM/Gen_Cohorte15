package co.boleteriacentral.boleteria_api.controller;

import co.boleteriacentral.boleteria_api.dto.EventoRequest;
import co.boleteriacentral.boleteria_api.dto.EventoResponse;
import co.boleteriacentral.boleteria_api.model.Evento;
import co.boleteriacentral.boleteria_api.service.EventoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@Tag(name = "Eventos", description = "La cartelera: consultar, crear, cambiar y eliminar eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    @Operation(summary = "Lista los eventos, del más próximo al más lejano")
    public ResponseEntity<List<EventoResponse>> listar() {
        List<EventoResponse> eventos = eventoService.listar().stream()
                .map(this::aRespuesta)
                .toList();
        return ResponseEntity.ok(eventos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulta un evento con las boletas disponibles")
    public ResponseEntity<EventoResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(aRespuesta(eventoService.buscarPorId(id)));
    }

    @PostMapping
    @Operation(summary = "Crea un evento")
    public ResponseEntity<EventoResponse> crear(@Valid @RequestBody EventoRequest request) {
        Evento creado = eventoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(aRespuesta(creado));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cambia los datos de un evento")
    public ResponseEntity<EventoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody EventoRequest request) {
        return ResponseEntity.ok(aRespuesta(eventoService.actualizar(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un evento que todavía no tiene boletas vendidas")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        eventoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private EventoResponse aRespuesta(Evento evento) {
        return EventoResponse.desde(evento, eventoService.boletasVendidas(evento.getId()));
    }
}
