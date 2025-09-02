package producto.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import producto.exceptions.validations.ProductNotExistException;
import producto.mapper.ProductoMapper;
import producto.model.dto.ProductoDTO;
import producto.model.entities.Producto;
import producto.repository.IProductoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final IProductoRepository repository;

    // Obtener todos los productos como DTO
    public List<ProductoDTO> obtenerTodosProductos() {
        return repository.findAll()
                .stream()
                .map(ProductoMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Obtener producto por id como DTO
    public ProductoDTO obtenerProductoPorId(Long id) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ProductNotExistException(
                        "No se encuentra el producto con el id indicado: " + id));
        return ProductoMapper.toDTO(producto);
    }

    // Crear nuevo producto y devolver DTO
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {
        Producto productoEntidad = ProductoMapper.toEntity(productoDTO);
        Producto guardado = repository.save(productoEntidad);
        return ProductoMapper.toDTO(guardado);
    }

    // Reducir stock de un producto
    public void reducirStock(Long id, int cantidad) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }

        producto.setStock(producto.getStock() - cantidad);
        repository.save(producto);
    }
}

