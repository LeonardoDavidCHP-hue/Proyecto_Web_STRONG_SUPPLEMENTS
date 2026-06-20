package carrito.carrito5.Repository;

import carrito.carrito5.Entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto,Long> {

    //Buscar por nombre

    Page<Producto> findByNombreContaining(String nombre, Pageable pageable);
   //Buscar por marca
    Page<Producto> findByMarcaId(Long id , Pageable pageable);


}
