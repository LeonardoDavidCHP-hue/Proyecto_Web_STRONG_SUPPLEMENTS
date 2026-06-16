package carrito.carrito5.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarritoAgregar {


    private Long productoId;
    private int cantidad;
}
