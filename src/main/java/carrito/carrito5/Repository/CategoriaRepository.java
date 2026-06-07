package carrito.carrito5.Repository;

import carrito.carrito5.Entity.Controller.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria,Long> {
}
