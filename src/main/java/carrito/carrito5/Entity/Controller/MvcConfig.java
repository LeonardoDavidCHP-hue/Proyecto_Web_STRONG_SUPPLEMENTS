package carrito.carrito5.Entity.Controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String rutaProyecto = Paths.get(".").toAbsolutePath().normalize().toString();
        String rutaUploads = "file:" + rutaProyecto + "/uploads/";

        // Mapea la URL /css/images/** o /imagenes-productos/** hacia la carpeta externa
        registry.addResourceHandler("/css/images/**")
                .addResourceLocations(rutaUploads);
    }
}
