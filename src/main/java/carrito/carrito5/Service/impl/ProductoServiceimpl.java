package carrito.carrito5.Service.impl;

import carrito.carrito5.Entity.Categoria;
import carrito.carrito5.Entity.Marca;
import carrito.carrito5.Entity.Producto;
import carrito.carrito5.Entity.ProductoDto;
import carrito.carrito5.Repository.CategoriaRepository;
import carrito.carrito5.Repository.MarcaRepository;
import carrito.carrito5.Repository.ProductoRepository;
import carrito.carrito5.Service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class ProductoServiceimpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    private final String RUTA_RAIZ = Paths.get(".").toAbsolutePath().normalize().toString();
    private final String RUTA_UPLOADS = RUTA_RAIZ + File.separator + "uploads" + File.separator;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto buscar(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(ProductoDto dto) throws IOException {

        Categoria categoria = categoriaRepository.findById(dto.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Marca marca = marcaRepository.findById(dto.getIdMarca())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

        String nombreImagen = UUID.randomUUID() + "_" + dto.getImagen().getOriginalFilename();

        File directorio = new File(RUTA_UPLOADS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        File archivo = new File(RUTA_UPLOADS + nombreImagen);
        dto.getImagen().transferTo(archivo);

        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        p.setImagen(nombreImagen);
        p.setCategoria(categoria);
        p.setMarca(marca);

        return productoRepository.save(p);
    }

    public Producto actualizar(Long id, ProductoDto dto) throws IOException {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Categoria categoria = categoriaRepository.findById(dto.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Marca marca = marcaRepository.findById(dto.getIdMarca())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        p.setCategoria(categoria);
        p.setMarca(marca);

        if (dto.getImagen() != null && !dto.getImagen().isEmpty()) {

            String imagenAnterior = p.getImagen();

            String nombreImagen = UUID.randomUUID() + "_" + dto.getImagen().getOriginalFilename();

            File archivo = new File(RUTA_UPLOADS + nombreImagen);
            dto.getImagen().transferTo(archivo);

            p.setImagen(nombreImagen);

            if (imagenAnterior != null && !imagenAnterior.isEmpty()) {
                File archivoViejo = new File(RUTA_UPLOADS + imagenAnterior);

                if (archivoViejo.exists()) {
                    boolean borrado = archivoViejo.delete();
                    if (borrado) {
                        System.out.println("Imagen anterior eliminada: " + imagenAnterior);
                    }
                }
            }
        }

        return productoRepository.save(p);
    }

    public void eliminar(Long id) {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (p.getImagen() != null && !p.getImagen().isEmpty()) {
            File archivoImagen = new File(RUTA_UPLOADS + p.getImagen());

            if (archivoImagen.exists()) {
                boolean eliminado = archivoImagen.delete();
                if (eliminado) {
                    System.out.println("Imagen borrada con éxito: " + p.getImagen());
                }
            }
        }

        productoRepository.deleteById(id);
    }

    @Override
    public Page<Producto> listarprpductospage(String nombre, Long MarcaId, int pag) {
        Pageable pageable1= PageRequest.of(pag,8);

        if(MarcaId!=null){
            return productoRepository.findByMarcaId(MarcaId,pageable1);
        }

        // Solo nombre
        if (nombre != null &&
                !nombre.isBlank()) {

            return productoRepository
                    .findByNombreContaining(
                            nombre,
                            pageable1);
        }
        return productoRepository.findAll(pageable1);
    }
}