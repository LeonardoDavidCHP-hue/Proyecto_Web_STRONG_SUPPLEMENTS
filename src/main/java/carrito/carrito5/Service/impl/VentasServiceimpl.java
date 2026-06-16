    package carrito.carrito5.Service.impl;

    import carrito.carrito5.Entity.*;
    import carrito.carrito5.Repository.ProductoRepository;
    import carrito.carrito5.Repository.VentaRepository;
    import carrito.carrito5.Service.VentasService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;

    import java.util.List;

    @Service
    public class VentasServiceimpl implements VentasService {

      @Autowired
      private ProductoRepository productoRepository;

      @Autowired
      private VentaRepository ventaRepository;

        public Venta guardarVenta(Cliente cliente, List<CarritoItem> carrito) {

            Venta venta = new Venta();
            venta.setCliente(cliente);

            double total = 0;

            for (CarritoItem item : carrito) {

                Producto producto = productoRepository.findById(item.getProductoId())
                        .orElseThrow();

                DetalleVenta detalle = new DetalleVenta();
                detalle.setProducto(producto);
                detalle.setCantidad(item.getCantidad());
                detalle.setPrecio(item.getPrecio());
                detalle.setSubtotal(item.getSubtotal());
                detalle.setVenta(venta);

                venta.getDetalles().add(detalle);

                total += item.getSubtotal();
            }

            venta.setTotal(total);

            return ventaRepository.save(venta);
        }
    }