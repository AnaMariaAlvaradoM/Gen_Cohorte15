package co.taquilla.taquilla_api.controller;

import co.taquilla.taquilla_api.dto.CompraRequest;
import co.taquilla.taquilla_api.dto.CompraResponse;
import co.taquilla.taquilla_api.service.CompraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping
    public ResponseEntity<CompraResponse> comprar(@Valid @RequestBody CompraRequest request) {
        CompraResponse compra = compraService.comprar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(compra);
    }
}
