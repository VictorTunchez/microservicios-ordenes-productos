package orden.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import orden.dto.OrdenDTO;
import orden.dto.OrdenDetalleDTO;
import orden.dto.ProductoDTO;
import orden.exception.validation.InsufficientStockException;
import orden.mapper.OrdenMapper;
import orden.model.DetalleOrden;
import orden.model.Orden;
import orden.repository.IOrdenRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrdenService implements IOrdenService {

    private final IOrdenRepository repositorio;
    private final RestTemplate plantillaRest = new RestTemplate();
    private final OrdenProductosService ordenProductosService;

    @Override
    public List<OrdenDTO> obtenerTodos() {
        return repositorio.findAll().stream()
                .map(OrdenMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrdenDTO obtenerPorId(Long id) {
        return repositorio.findById(id)
                .map(OrdenMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Orden con id " + id + " no encontrado"));
    }

    @Override
    public OrdenDTO crear(OrdenDTO dto) {
        Orden orden = OrdenMapper.toEntity(dto);

        double total = 0;
        for (OrdenDetalleDTO itemDTO : dto.getItems()) {
            ProductoDTO producto = ordenProductosService.obtenerProducto(itemDTO.getProductoId());

            if (producto.getStock() < itemDTO.getCantidad()) {
                throw new InsufficientStockException("Producto " + producto.getNombre() + " sin stock suficiente");
            }

            ordenProductosService.reducirStock(itemDTO.getProductoId(), itemDTO.getCantidad());

            DetalleOrden detalle = orden.getItems().stream()
                    .filter(d -> d.getProductoId().equals(itemDTO.getProductoId()))
                    .findFirst().orElseThrow();
            detalle.setPrecioUnitario(producto.getPrecio());

            total += producto.getPrecio() * itemDTO.getCantidad();
        }

        orden.setMontoTotal(total);
        Orden guardado = repositorio.save(orden);
        guardado.getItems().forEach(item -> System.out.println("Precio item: " + item.getPrecioUnitario()));
        return OrdenMapper.toDTO(guardado);
    }
}



