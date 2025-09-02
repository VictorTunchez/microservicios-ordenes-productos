package orden.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class OrdenDTO {
    private Long id;

    @NotBlank(message = "El nombre del cliente no puede estar vacío")
    private String nombreCliente;

    @Schema(hidden = true)
    private LocalDate fechaOrden;
    @Schema(hidden = true)
    private Double montoTotal;

    @NotEmpty(message = "El pedido debe contener al menos un producto")
    private List<OrdenDetalleDTO> items; // productos y cantidades
}

