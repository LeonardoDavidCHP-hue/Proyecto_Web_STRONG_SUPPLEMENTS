package carrito.carrito5.Service;

import carrito.carrito5.Entity.Categoria;

import java.util.List;

public interface CategoriaService {

    List<Categoria> listar();

    Categoria buscarPorId(Long id);

    Categoria guardar(Categoria categoria);

    void eliminar(Long id);

    Categoria actulizar(Long id , Categoria  categoria);
}
