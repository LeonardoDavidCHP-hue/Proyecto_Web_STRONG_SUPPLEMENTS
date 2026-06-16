package carrito.carrito5.Controller;

import carrito.carrito5.Entity.Controller.CarritoDto;
import carrito.carrito5.Entity.Controller.CarritoItem;
import carrito.carrito5.Entity.Controller.Cliente;
import carrito.carrito5.Entity.Controller.Producto;
import carrito.carrito5.Repository.ClienteRepository;
import carrito.carrito5.Repository.ProductoRepository;
import carrito.carrito5.Service.VentasService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tienda")
public class CarritoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private VentasService ventaService;

    @GetMapping
    public String productos(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "productos";
    }

    @PostMapping("/carrito/agregar")
    public String agregar(@ModelAttribute CarritoDto dto,
                          HttpSession session) {

        Producto p = productoRepository.findById(dto.getProductoId())
                .orElseThrow();

        List<CarritoItem> carrito =
                (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito == null) {
            carrito = new ArrayList<>();
        }

        boolean existe = false;

        for (CarritoItem carro : carrito) {
            if (carro.getProductoId().equals(p.getId())) {
                carro.setCantidad(carro.getCantidad() + dto.getCantidad());
                carro.setSubtotal(carro.getPrecio() * carro.getCantidad());
                existe = true;
                break;
            }
        }

        if (!existe) {
            carrito.add(new CarritoItem(
                    p.getId(),
                    p.getNombre(),
                    p.getPrecio(),
                    dto.getCantidad()
            ));
        }

        session.setAttribute("carrito", carrito);

        return "redirect:/tienda";
    }

    @GetMapping("/carrito")
    public String verCarrito(HttpSession session, Model model) {

        List<CarritoItem> carrito =
                (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito == null) carrito = new ArrayList<>();

        double total = carrito.stream()
                .mapToDouble(CarritoItem::getSubtotal)
                .sum();

        model.addAttribute("carrito", carrito);
        model.addAttribute("total", total);

        return "carrito";
    }

    @PostMapping("/carrito/comprar")
    public String comprar(HttpSession session ,Authentication aut) {

        List<CarritoItem> carrito =
                (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito == null || carrito.isEmpty()) {
            return "redirect:/tienda/carrito";
        }

        if(aut==null|| !aut.isAuthenticated()){
            return "redirect:/login";
        }
        String user=aut.getName();



        Cliente cliente = clienteRepository.findBynombre(user).orElseThrow(()->new RuntimeException("ClienTE nO Enctrado"));

        ventaService.guardarVenta(cliente, carrito);

        session.removeAttribute("carrito");

        return "redirect:/tienda";
    }
}