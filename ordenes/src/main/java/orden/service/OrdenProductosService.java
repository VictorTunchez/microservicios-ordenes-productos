package orden.service;

import lombok.RequiredArgsConstructor;
import orden.dto.ProductoDTO;
import orden.exception.validation.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class OrdenProductosService {

    @Value("${PRODUCTOS_SERVICE_URL_DOCKER:http://localhost:8080}")
    private String productosServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public  ProductoDTO obtenerProducto(Long id) {
        try {
            String url = productosServiceUrl + "/api/productos/" + id;
            return restTemplate.getForObject(
                    url,
                    ProductoDTO.class
            );
        } catch (HttpClientErrorException.NotFound e) {
            throw new ProductNotFoundException("Producto con id " + id + " no encontrado");
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar el producto: " + id, e);
        }
    }

    public void reducirStock(Long productoId, int cantidad) {
        try {
            String url = productosServiceUrl+"/api/productos/" + productoId + "/reducir-stock?cantidad=" + cantidad;
            restTemplate.put(url, null);
        } catch (Exception e) {
            throw new RuntimeException("Error al reducir stock del producto: " + productoId,e);
        }
    }
}
