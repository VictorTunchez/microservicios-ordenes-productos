package producto.mapper;

import org.springframework.stereotype.Component;
import producto.model.dto.ProductoDTO;
import producto.model.entities.Producto;

@Component
public class ProductoMapper {

    private ProductoMapper() {} // Evita instanciación

    public static ProductoDTO toDTO(Producto producto) {
        return new ProductoDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock()
        );
    }

    public static Producto toEntity(ProductoDTO dto) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .precio(dto.getPrecio())
                .stock(dto.getStock() != null ? dto.getStock() : 0)
                .descripcion("")
                .estado(true)
                .build();
    }
}

