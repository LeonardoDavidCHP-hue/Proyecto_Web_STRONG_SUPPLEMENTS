package carrito.carrito5.Service;

import carrito.carrito5.Entity.CarritoItem;
import carrito.carrito5.Entity.Cliente;
import carrito.carrito5.Entity.Venta;

import java.util.List;

public interface VentasService {


    Venta guardarVenta(Cliente cliente, List<CarritoItem> carrito);
}
