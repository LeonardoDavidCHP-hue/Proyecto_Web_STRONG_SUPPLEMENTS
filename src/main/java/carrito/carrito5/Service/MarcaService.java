package carrito.carrito5.Service;

import carrito.carrito5.Entity.Marca;

import java.util.List;

public interface MarcaService {

    List<Marca> listar();

    Marca buscarPorId(Long id);

    Marca guardar(Marca marca);

    void eliminar(Long id);

    Marca actulizar(Long id , Marca marca);
}
