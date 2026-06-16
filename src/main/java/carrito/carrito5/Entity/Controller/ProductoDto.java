package carrito.carrito5.Entity.Controller;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ProductoDto {

    private String nombre;
    private double precio;
    private MultipartFile imagen; // 👈 ARCHIVO
    private Long idCategoria;
    private Long idMarca;
}
