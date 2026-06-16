package carrito.carrito5.Service.impl;

import carrito.carrito5.Entity.Cliente;
import carrito.carrito5.Entity.UsuarioRegistro;
import carrito.carrito5.Repository.ClienteRepository;
import carrito.carrito5.Roles.Rol;
import carrito.carrito5.Roles.Usuario;
import carrito.carrito5.Repository.RolRepository;
import carrito.carrito5.Repository.UsuarioRepository;
import carrito.carrito5.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioServiceimpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public Usuario registrarCliente(UsuarioRegistro registroDTO) {
        // 1. Validar si el username ya está en uso
        if (usuarioRepository.findByUsername(registroDTO.getUsername()).isPresent()) {
            throw new RuntimeException("El nombre de usuario ya existe.");
        }

        // 2. Buscar el rol CLIENTE en la base de datos
        Rol rolCliente = rolRepository.findByNombre("ROLE_CLIENTE")
                .orElseThrow(() -> new RuntimeException("Error: El rol ROLE_CLIENTE no existe en la base de datos. Asegúrate de haber ejecutado los inserts."));

        // 3. Crear la nueva entidad Usuario
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(registroDTO.getUsername());

        // 🔒 Guardamos en texto plano porque usas NoOpPasswordEncoder
        nuevoUsuario.setPassword(registroDTO.getPassword());
        nuevoUsuario.setActivo(true);

        // 4. Asignar el rol a la lista de roles del usuario
        List<Rol> roles = new ArrayList<>();
        roles.add(rolCliente);
        nuevoUsuario.setRoles(roles);

        // 5. Guardar en la base de datos (se insertará en 'usuarios' y en 'usuarios_roles' automáticamente)
        Usuario usarioguardado=usuarioRepository.save(nuevoUsuario);

        Cliente nuevo = new Cliente();
        nuevo.setNombre(usarioguardado.getUsername());
        clienteRepository.save(nuevo);

        return usarioguardado;

    }
}