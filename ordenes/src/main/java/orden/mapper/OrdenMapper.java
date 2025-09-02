package orden.mapper;

import orden.dto.OrdenDTO;
import orden.dto.OrdenDetalleDTO;
import orden.model.DetalleOrden;
import orden.model.Orden;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrdenMapper {

    public static OrdenDTO toDTO(Orden orden) {
        OrdenDTO dto = new OrdenDTO();
        dto.setId(orden.getId());
        dto.setNombreCliente(orden.getNombreCliente());
        dto.setFechaOrden(orden.getFechaPedido());
        dto.setMontoTotal(orden.getMontoTotal());

        List<OrdenDetalleDTO> itemsDTO = orden.getItems().stream().map(item -> {
            OrdenDetalleDTO itemDTO = new OrdenDetalleDTO();
            itemDTO.setProductoId(item.getProductoId());
            itemDTO.setCantidad(item.getCantidad());
            itemDTO.setPrecioUnitario(item.getPrecioUnitario());
            return itemDTO;
        }).collect(Collectors.toList());

        dto.setItems(itemsDTO);
        return dto;
    }

    public static Orden toEntity(OrdenDTO dto) {
        Orden orden = new Orden();
        orden.setNombreCliente(dto.getNombreCliente());
        orden.setFechaPedido(LocalDate.now());

        List<DetalleOrden> items = new ArrayList<>();
        dto.getItems().forEach(itemDTO -> {
            DetalleOrden detalle = new DetalleOrden();
            detalle.setProductoId(itemDTO.getProductoId());
            detalle.setCantidad(itemDTO.getCantidad());
            detalle.setOrden(orden); // <--- clave: setear la orden padre
            items.add(detalle);
        });

        orden.setItems(items);
        return orden;
    }

}
