package carrito.carrito5.Service.impl;

import carrito.carrito5.Entity.Categoria;
import carrito.carrito5.Repository.CategoriaRepository;
import carrito.carrito5.Service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceimpl implements CategoriaService {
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
