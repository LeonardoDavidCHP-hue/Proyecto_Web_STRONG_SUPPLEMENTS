package carrito.carrito5.Controller;

import carrito.carrito5.Entity.UsuarioRegistro;
import carrito.carrito5.Service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;
   @GetMapping("/")
   public String raiz(){
       return "redirect:/login";
   }
    // 🔑 Mostrar la pantalla de Login
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    // 📝 Mostrar la pantalla de Registro
    @GetMapping("/registro")
    public String mostrarRegistro(Model model,
                                  @RequestParam(value = "error", required = false, defaultValue = "") String error) {

        model.addAttribute("usuario", new UsuarioRegistro());

        // Validamos si el texto no viene vacío
        if (!error.isEmpty()) {
            model.addAttribute("error", error);
        }
        return "registro";
    }

    // 💾 Procesar el formulario de Registro
    @PostMapping("/registro/guardar")
    public String registrarNuevoUsuario(@ModelAttribute("usuario") UsuarioRegistro registro) {
        try {
            usuarioService.registrarCliente(registro);
            return "redirect:/login?registrado=true";
        } catch (RuntimeException e) {
            return "redirect:/registro?error=" + e.getMessage();
        }
    }
}