package carrito.carrito5.Entity.Controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarritoItem {
    private Long productoId;
    private String nombre;
    private double precio;
    private int cantidad;
    private double subtotal;

    public CarritoItem(Long productoId, String nombre, double precio, int cantidad) {
        this.productoId = productoId;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.subtotal = precio * cantidad;
    }
}
