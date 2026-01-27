package pe.gob.sunass.inventario_apps.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import pe.gob.sunass.inventario_apps.security.CustomUserDetailsService;
import pe.gob.sunass.inventario_apps.security.JwtFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;
    private final JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {

        AuthenticationManagerBuilder authBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);

        authBuilder
                .userDetailsService(customUserDetailsService)
                .passwordEncoder(passwordEncoder());

        return authBuilder.build();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf().disable()

                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)

                .and()
                .authorizeRequests()

                // ========================
                // SWAGGER / DOCS (PÚBLICO)
                // ========================
                .antMatchers(
                        "/swagger-ui/**",
                        "/v3/api-docs/**"
                ).permitAll()

                // ========================
                // AUTH (LOGIN)
                // ========================
                .antMatchers("/auth/**").permitAll()

                // ========================
                // USUARIOS (SOLO ADMIN)
                // ========================
                .antMatchers("/usuarios/**")
                .hasRole("ADMIN")

                // ========================
                // PROYECTOS
                // ========================

                // Ver proyectos
                .antMatchers(HttpMethod.GET, "/api/proyectos/**")
                .hasAnyRole("ADMIN", "ANALISTA", "DESARROLLADOR", "CONSULTA")

                // Crear proyectos
                .antMatchers(HttpMethod.POST, "/api/proyectos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                // Actualizar / cambiar estado
                .antMatchers(HttpMethod.PUT, "/api/proyectos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                .antMatchers(HttpMethod.PATCH, "/api/proyectos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                // Eliminar proyectos
                .antMatchers(HttpMethod.DELETE, "/api/proyectos/**")
                .hasRole("ADMIN")

                // ========================
                // FASES (CONFIGURACIÓN)
                // ========================

                // Ver fases
                .antMatchers(HttpMethod.GET, "/api/fases/**")
                .hasAnyRole("ADMIN", "ANALISTA", "DESARROLLADOR", "CONSULTA")

                // Crear / modificar fases
                .antMatchers(HttpMethod.POST, "/api/fases/**")
                .hasRole("ADMIN")

                .antMatchers(HttpMethod.PUT, "/api/fases/**")
                .hasRole("ADMIN")

                .antMatchers(HttpMethod.PATCH, "/api/fases/**")
                .hasRole("ADMIN")

                // ========================
                // CAMPOS DE FASE
                // ========================
                .antMatchers("/api/campos-fase/**")
                .hasRole("ADMIN")

                // ========================
                // VALORES DE CAMPOS (FASES)
                // ========================

                // Registrar valores
                .antMatchers(HttpMethod.POST, "/api/valores-campo/**")
                .hasAnyRole("ADMIN", "ANALISTA", "DESARROLLADOR")

                // Ver valores
                .antMatchers(HttpMethod.GET, "/api/valores-campo/**")
                .hasAnyRole("ADMIN", "ANALISTA", "DESARROLLADOR")

                // ========================
                // ARCHIVOS
                // ========================

                // Subir archivos
                .antMatchers(HttpMethod.POST, "/api/archivos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                // Ver archivos
                .antMatchers(HttpMethod.GET, "/api/archivos/**")
                .authenticated()

                // ========================
                // APLICATIVOS
                // ========================

                // Ver aplicativos
                .antMatchers(HttpMethod.GET, "/aplicativos/**")
                .hasAnyRole("ADMIN", "ANALISTA", "DESARROLLADOR", "CONSULTA")

                // Crear / actualizar
                .antMatchers(HttpMethod.POST, "/aplicativos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                .antMatchers(HttpMethod.PUT, "/aplicativos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                .antMatchers(HttpMethod.PATCH, "/aplicativos/**")
                .hasAnyRole("ADMIN", "ANALISTA")

                // Eliminar
                .antMatchers(HttpMethod.DELETE, "/aplicativos/**")
                .hasRole("ADMIN")

                // ========================
                // TODOS LOS DEMAS ENDPOINTS NO MENCIONADOS
                // ========================
                .anyRequest().authenticated()

                .and()
                .httpBasic().disable();

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    }
