package carrito.carrito5.Controller;

import carrito.carrito5.Entity.Producto;
import carrito.carrito5.Entity.ProductoDto;
import carrito.carrito5.Service.CategoriaService;
import carrito.carrito5.Service.MarcaService;
import carrito.carrito5.Service.impl.CategoriaServiceimpl;
import carrito.carrito5.Service.impl.MarcaServiceimpl;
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


    // 📌 LISTAR PRODUCTOS
    @GetMapping
    public String productos(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "matenimientoproducto";
    }

    // 📌 MOSTRAR FORMULARIO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("producto", new ProductoDto());
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("marcas", marcaService.listar());

        return "mantenimiento";
    }

    // 📌 GUARDAR PRODUCTO
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute ProductoDto dto) throws IOException {

        productoService.guardar(dto);
        return "redirect:/productos";
    }

    // 📌 EDITAR FORM
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Producto p = productoService.buscar(id);

        ProductoDto dto = new ProductoDto();
        dto.setNombre(p.getNombre());
        dto.setPrecio(p.getPrecio());
        dto.setIdMarca(p.getMarca().getId());
        dto.setIdCategoria(p.getCategoria().getId());





        model.addAttribute("producto", dto);
        model.addAttribute("id", id);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("marcas", marcaService.listar());

        return "actualizarproducto";
    }

    // 📌 ACTUALIZAR PRODUCTO
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute ProductoDto dto) throws IOException {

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
