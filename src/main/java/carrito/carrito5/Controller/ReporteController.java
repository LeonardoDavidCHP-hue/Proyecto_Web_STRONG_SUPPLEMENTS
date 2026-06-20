package carrito.carrito5.Controller;

import carrito.carrito5.Service.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@Controller
public class ReporteController {
    @Autowired
    private ReporteService reporteService;

    @GetMapping("/factura/{id}")
    public ResponseEntity<byte[]> generarFactura(@PathVariable Long id) throws Exception {

        byte[] pdf = reporteService.generarFactura(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=factura.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);


    }
}
