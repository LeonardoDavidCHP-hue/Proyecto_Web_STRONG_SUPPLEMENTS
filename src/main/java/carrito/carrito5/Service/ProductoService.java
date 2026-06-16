package carrito.carrito5.Service;

import carrito.carrito5.Entity.Producto;
import carrito.carrito5.Entity.ProductoDto;

import java.io.IOException;
import java.util.List;

public interface ProductoService {

    List<Producto> listar();
    Producto buscar(Long id);

    Producto guardar(ProductoDto dto) throws IOException;

    Producto actualizar(Long id, ProductoDto dto) throws IOException;

    void eliminar(Long id);

}
