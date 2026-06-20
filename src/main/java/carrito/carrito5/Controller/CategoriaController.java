package carrito.carrito5.Controller;

import carrito.carrito5.Entity.Categoria;
import carrito.carrito5.Service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    @Autowired
    private CategoriaService categoriaService;

    // 📌 LISTAR CATEGORÍAS (Vista Principal)
    @GetMapping
    public String categorias(Model model) {
        model.addAttribute("categorias", categoriaService.listar());

        // Objetos vacíos para mapear los formularios de los modales
        model.addAttribute("categoriaNueva", new Categoria());
        model.addAttribute("categoriaEditar", new Categoria());
        return "mantenimientocategoria";
    }

    // 📌 GUARDAR CATEGORÍA
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("categoriaNueva") Categoria categoria) {
        categoriaService.guardar(categoria);
        return "redirect:/categorias";
    }

    // 📌 ACTUALIZAR CATEGORÍA
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute("categoriaEditar") Categoria categoria) {
        categoriaService.actulizar(id, categoria); // Usando tu método 'actulizar' del Service
        return "redirect:/categorias";
    }

    // 📌 ELIMINAR CATEGORÍA
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return "redirect:/categorias";
    }
}

