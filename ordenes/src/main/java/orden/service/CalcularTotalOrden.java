package orden.service;

import orden.dto.OrdenDetalleDTO;
import orden.dto.ProductoDTO;
import orden.exception.validation.InsufficientStockException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalcularTotalOrden {

    public double calcularTotal(List<OrdenDetalleDTO> items, OrdenProductosService ordenProductosService) {
        double total = 0;
        for (OrdenDetalleDTO itemDTO : items) {
            ProductoDTO producto = ordenProductosService.obtenerProducto(itemDTO.getProductoId());

            if (producto.getStock() < itemDTO.getCantidad()) {
                throw new InsufficientStockException(
                        "Producto " + producto.getNombre() + " sin stock suficiente"
                );
            }

            total += producto.getPrecio() * itemDTO.getCantidad();
        }
        return total;
    }
}
