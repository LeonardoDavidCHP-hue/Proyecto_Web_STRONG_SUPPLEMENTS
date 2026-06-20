package carrito.carrito5.Controller;

import carrito.carrito5.Entity.Producto;
import carrito.carrito5.Entity.ProductoDto;
import carrito.carrito5.Service.CategoriaService;
import carrito.carrito5.Service.MarcaService;
import carrito.carrito5.Service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private MarcaService marcaService;

    // 📌 LISTAR PRODUCTOS (Vista principal con Modales integrados)
    @GetMapping
    public String productos(Model model) {
        model.addAttribute("productos", productoService.listar());
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("marcas", marcaService.listar());

        // Objetos vacíos para los formularios dentro de los modales
        model.addAttribute("productoNuevo", new ProductoDto());
        model.addAttribute("productoEditar", new ProductoDto());
        return "matenimientoproducto";
    }

    // 📌 GUARDAR PRODUCTO (Procesa y redirige al listado)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("productoNuevo") ProductoDto dto) throws IOException {
        productoService.guardar(dto);
        return "redirect:/productos";
    }

    // 📌 ACTUALIZAR PRODUCTO (Procesa y redirige al listado)
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute("productoEditar") ProductoDto dto) throws IOException {
        productoService.actualizar(id, dto);
        return "redirect:/productos";
    }

    // 📌 ELIMINAR PRODUCTO
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }
}