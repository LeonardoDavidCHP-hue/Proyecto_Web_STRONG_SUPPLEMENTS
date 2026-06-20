package carrito.carrito5.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int cantidad;
    private double precio;
    private double subtotal;

    @ManyToOne
    private Producto producto;

    @ManyToOne
    private Venta venta;

    public String getNombreProducto() {
        return producto.getNombre();
    }
}
