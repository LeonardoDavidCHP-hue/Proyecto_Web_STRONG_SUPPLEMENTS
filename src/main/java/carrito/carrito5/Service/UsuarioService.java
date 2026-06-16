package carrito.carrito5.Service;

import carrito.carrito5.Entity.UsuarioRegistro;
import carrito.carrito5.Roles.Usuario;

public interface UsuarioService {
    Usuario registrarCliente(UsuarioRegistro registroDTO);
}
