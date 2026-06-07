package carrito.carrito5.Service;

import carrito.carrito5.Entity.Controller.Categoria;
import carrito.carrito5.Entity.Controller.Marca;
import carrito.carrito5.Repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
@Autowired
private CategoriaRepository categoriaRepository;
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }

    public Categoria actulizar(Long id , Categoria  categoria){
        Categoria encontrado = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
        encontrado.setCategoria(categoria.getCategoria());
        return categoriaRepository.save(encontrado);

    }
}
