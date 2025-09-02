package orden.controller;

import lombok.RequiredArgsConstructor;
import orden.dto.OrdenDTO;
import orden.service.OrdenService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orden")
@RequiredArgsConstructor
public class OrdenController {

    private final OrdenService servicio;

    @GetMapping
    public List<OrdenDTO> obtenerTodos() {
        return servicio.obtenerTodos();
    }

    @GetMapping("/{id}")
    public OrdenDTO obtenerPorId(@PathVariable Long id) {
        return servicio.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<OrdenDTO> crear(@Validated @RequestBody OrdenDTO dto) {
        return ResponseEntity.ok(servicio.crear(dto));
    }
}

