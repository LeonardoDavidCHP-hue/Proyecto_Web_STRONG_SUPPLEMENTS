package carrito.carrito5.Repository;

import carrito.carrito5.Roles.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    Optional<Usuario>findByUsername(String username);
}
