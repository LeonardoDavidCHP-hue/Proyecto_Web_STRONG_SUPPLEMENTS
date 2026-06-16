package carrito.carrito5.Repository;

import carrito.carrito5.Entity.Controller.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {

    Optional<Cliente>findBynombre(String nombre);
}
