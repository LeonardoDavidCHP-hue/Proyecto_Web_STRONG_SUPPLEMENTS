package carrito.carrito5.Controller;

import carrito.carrito5.Entity.Marca;
import carrito.carrito5.Service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/marcas")
public class MarcaController {

    @Autowired
    private MarcaService marcaService;

    // 📌 LISTAR MARCAS (Vista Principal)
    @GetMapping
    public String marcas(Model model) {
        model.addAttribute("marcas", marcaService.listar());

        // Objetos vacíos asignados a los modales correspondientes
        model.addAttribute("marcaNueva", new Marca());
        model.addAttribute("marcaEditar", new Marca());
        return "mantenimientomarca";
    }

    // 📌 GUARDAR MARCA
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("marcaNueva") Marca marca) {
        marcaService.guardar(marca);
        return "redirect:/marcas";
    }

    // 📌 ACTUALIZAR MARCA
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute("marcaEditar") Marca marca) {
        marcaService.actulizar(id, marca); // Usando tu método 'actulizar' del Service
        return "redirect:/marcas";
    }

    // 📌 ELIMINAR MARCA
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        marcaService.eliminar(id);
        return "redirect:/marcas";
    }
}