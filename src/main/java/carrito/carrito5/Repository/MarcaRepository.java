package carrito.carrito5.Repository;

import carrito.carrito5.Entity.Controller.Categoria;
import carrito.carrito5.Entity.Controller.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca,Long> {

}
