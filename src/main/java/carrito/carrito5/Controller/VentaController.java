package carrito.carrito5.Controller;

import carrito.carrito5.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
@Controller
public class VentaController {

    @Autowired
    private VentaRepository ventaRepository;

    @GetMapping("/mis-compras")
    public String listar(Model model) {

        model.addAttribute("ventas", ventaRepository.findAll());

        return "ventas";
    }
}
