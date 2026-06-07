package carrito.carrito5.Entity.Controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarritoDto {


    private Long productoId;
    private int cantidad;
}
