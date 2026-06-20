package carrito.carrito5.Config;

import carrito.carrito5.Service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    // 🚨 Corrección: Añadido 'throws Exception' requerido por .build()
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        return httpSecurity
                .authorizeHttpRequests(auth -> auth
                        // Recursos estáticos públicos
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/images2/**").permitAll()

                        // La raíz y el catálogo principal son públicos (para que puedan ver los productos)
                        .requestMatchers("/", "/tienda", "/registro/**","/login").permitAll()

                        // Solo el usuario con rol ADMIN puede entrar al mantenimiento de productos
                        .requestMatchers("/productos/**","/mis-compras").hasRole("ADMIN")

                        // Agregar al carrito, ver el carrito y comprar requiere estar autenticado (cualquier rol)
                        .requestMatchers("/tienda/carrito/**").authenticated()

                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")                // 👈 Le dice a Spring que use nuestro @GetMapping("/login")
                        .defaultSuccessUrl("/tienda", true) // 👈 Obliga a redirigir al catálogo tras un login correcto
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/tienda")
                        .permitAll()
                )
                .build();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}