package producto.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import producto.model.dto.ProductoDTO;
import producto.model.entities.Producto;
import producto.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService service;

    // Obtener todos los productos como DTO
    @GetMapping
    public List<ProductoDTO> obtenerTodosProductos() {
        return service.obtenerTodosProductos();
    }

    // Obtener producto por id como DTO
    @GetMapping("/{id}")
    public ProductoDTO obtenerProductoPorId(@PathVariable Long id){
        return service.obtenerProductoPorId(id);
    }

    // Crear nuevo producto y devolver DTO
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoDTO agregarProducto(@Validated @RequestBody ProductoDTO productoDTO){
        return this.service.crearProducto(productoDTO);
    }

    @PutMapping("/{id}/reducir-stock")
    public ResponseEntity<String> reducirStock(@PathVariable Long id, @RequestParam int cantidad) {
        service.reducirStock(id, cantidad);
        return ResponseEntity.ok("Stock actualizado correctamente");
    }

}




