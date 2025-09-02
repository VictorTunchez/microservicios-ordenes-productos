package orden.service;

import orden.dto.OrdenDTO;

import java.util.List;

public interface IOrdenService {
    List<OrdenDTO> obtenerTodos();
    OrdenDTO obtenerPorId(Long id);
    OrdenDTO crear(OrdenDTO dto);
}
