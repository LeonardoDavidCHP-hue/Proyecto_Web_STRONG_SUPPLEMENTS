package carrito.carrito5.Service;

import carrito.carrito5.Entity.DetalleVenta;
import carrito.carrito5.Entity.Venta;
import carrito.carrito5.Repository.DetalleVentaRepository;
import carrito.carrito5.Repository.VentaRepository;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired

    private DetalleVentaRepository detalleVentaRepository;

    public byte[] generarFactura(Long ventaId) throws Exception {

        // 1. Buscar venta
        Venta venta = ventaRepository.findById(ventaId)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        // 2. Buscar detalles
        List<DetalleVenta> detalles =
                detalleVentaRepository.findByVentaId(ventaId);

        // 3. Cargar JRXML
        InputStream jrxml = getClass().getResourceAsStream(
                "/reportes/factura.jrxml"
        );

        // 4. Compilar reporte
        JasperReport report = JasperCompileManager.compileReport(jrxml);
        InputStream logo = getClass().getResourceAsStream("/reportes/logo5.png");


        // 5. Parámetros
        Map<String, Object> parametros = new HashMap<>();

        parametros.put("numeroVenta", venta.getId());
        parametros.put("cliente", venta.getCliente().getNombre());
        parametros.put("total", venta.getTotal());
        parametros.put("LOGO", logo);
        // 6. DataSource detalle
        JRBeanCollectionDataSource dataSource =
                new JRBeanCollectionDataSource(detalles);

        // 7. Llenar reporte
        JasperPrint jasperPrint = JasperFillManager.fillReport(
                report,
                parametros,
                dataSource
        );
        System.out.println("DETALLES: " + detalles.size());
        // 8. Exportar PDF
        return JasperExportManager.exportReportToPdf(jasperPrint);


    }
}
