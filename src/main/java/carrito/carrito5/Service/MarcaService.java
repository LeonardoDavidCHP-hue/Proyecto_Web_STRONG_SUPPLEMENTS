package carrito.carrito5.Service;

import carrito.carrito5.Entity.Controller.Marca;
import carrito.carrito5.Repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository repository;

    public List<Marca> listar() {
        return repository.findAll();
    }

    public Marca buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Marca guardar(Marca marca) {
        return repository.save(marca);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
    public Marca actulizar(Long id , Marca marca){
        Marca encontrado = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
        encontrado.setMarca(marca.getMarca());
        return repository.save(encontrado);

    }
}
