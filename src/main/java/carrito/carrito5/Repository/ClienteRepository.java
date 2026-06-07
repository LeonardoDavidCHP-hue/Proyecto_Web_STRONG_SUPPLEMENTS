package carrito.carrito5.Repository;

import carrito.carrito5.Entity.Controller.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
