package User.Management.Auth;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import User.Management.Model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

import javax.crypto.SecretKey;

@Service
public class JwtUtil {

    private final SecretKey key;
    private final long expirationTime;
    private final long refreshExpirationTime;

    public JwtUtil(@Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expirationTime,
            @Value("${jwt.refreshExpiration}") long refreshExpiration) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.expirationTime = expirationTime;
        this.refreshExpirationTime = refreshExpiration;
    }

    public String generateToken(User user, Boolean refresh) {
        long exp = refresh ? refreshExpirationTime : expirationTime;
        return Jwts.builder()
                .subject(user.getFaydaId())
                .claim("roles", user.getRole().stream().map(Enum::name).toList())
                .issuedAt(new Date())
                .signWith(key, Jwts.SIG.HS256)
                .expiration(new Date(System.currentTimeMillis() + exp))
                .compact();
    }

    public Claims validateToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (JwtException e) {
            System.out.println(e);
            return null;
        }
    }

    public String getClaimFromCookie(HttpServletRequest request) {
        String refreshToken = null;

        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("refreshToken".equals(cookie.getName())) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
            if (refreshToken != null) {
                Claims claims = validateToken(refreshToken);
                String faydaId = claims.getSubject();
                return faydaId;
            }
        }
        return null;

    }

}
