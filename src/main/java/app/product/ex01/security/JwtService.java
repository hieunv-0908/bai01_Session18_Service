package app.product.ex01.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

	private final String SECRET_KEY =
			"12345678901234567890123456789012345678901234567890";

	private Key getSignInKey() {
		return Keys.hmacShaKeyFor(
				SECRET_KEY.getBytes(StandardCharsets.UTF_8));
	}

	public String generateToken(String email) {

		return Jwts.builder()
				       .subject(email)
				       .issuedAt(new Date())
				       .expiration(
						       new Date(System.currentTimeMillis()
								                + 1000 * 60 * 60)
				       )
				       .signWith(getSignInKey())
				       .compact();
	}

	public String extractEmail(String token) {

		return Jwts.parser()
				       .verifyWith((SecretKey)getSignInKey())
				       .build()
				       .parseSignedClaims(token)
				       .getPayload()
				       .getSubject();
	}

	public boolean isTokenValid(String token) {

		try {
			Jwts.parser()
					.verifyWith((SecretKey)getSignInKey())
					.build()
					.parseSignedClaims(token);

			return true;
		} catch (Exception e) {
			return false;
		}
	}
}
