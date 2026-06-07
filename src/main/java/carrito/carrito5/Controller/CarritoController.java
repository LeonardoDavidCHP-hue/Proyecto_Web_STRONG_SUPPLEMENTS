package carrito.carrito5.Controller;

import carrito.carrito5.Entity.Controller.CarritoDto;
import carrito.carrito5.Entity.Controller.CarritoItem;
import carrito.carrito5.Entity.Controller.Cliente;
import carrito.carrito5.Entity.Controller.Producto;
import carrito.carrito5.Repository.ClienteRepository;
import carrito.carrito5.Repository.ProductoRepository;
import carrito.carrito5.Repository.VentaRepository;
import carrito.carrito5.Service.VentasService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CarritoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired

    private VentasService ventaService;



    // 🟢 VER PRODUCTOS
    @GetMapping("/")
    public String productos(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "productos";
    }

    // 🟡 AGREGAR AL CARRITO (POST)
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

        boolean existe = false ;

        for (CarritoItem carro : carrito)
            if(carro.getProductoId().equals(p.getId())){

                carro.setCantidad(carro.getCantidad()+dto.getCantidad());

                existe=true;
                break;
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

        return "redirect:/";
    }

    // 🟢 VER CARRITO (GET)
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

    // 🔴 COMPRAR (POST)
    @PostMapping("/carrito/comprar")
    public String comprar(HttpSession session) {

        List<CarritoItem> carrito =
                (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito == null || carrito.isEmpty()) {
            return "redirect:/carrito";
        }

        Cliente cliente = clienteRepository.findById(1L).orElseThrow();
        // (demo sin login)

        ventaService.guardarVenta(cliente, carrito);

        session.removeAttribute("carrito");

        return "redirect:/";
    }
}
