package carrito.carrito5.Repository;

import carrito.carrito5.Entity.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta,Long> {

    List<DetalleVenta>findByVentaId(Long id);
}
