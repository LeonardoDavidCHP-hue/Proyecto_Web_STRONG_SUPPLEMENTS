package carrito.carrito5.Repository;

import carrito.carrito5.Entity.Controller.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto,Long> {
}
