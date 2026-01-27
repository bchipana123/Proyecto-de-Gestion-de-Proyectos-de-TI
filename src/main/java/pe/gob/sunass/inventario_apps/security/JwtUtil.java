package pe.gob.sunass.inventario_apps.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Clave secreta (mínimo 32 caracteres para HS256)
    private static final String SECRET_KEY =
            "sunass_inventario_secreto_super_seguro_123";

    // Convertimos el String en una Key segura
    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // metodo quegenera el token
    public String generarToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())            // cuándo se creó
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60)
                )
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // metodo que lee el token
    public String obtenerUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key) // usamos la misma clave
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject(); // devuelve el username
    }
}
