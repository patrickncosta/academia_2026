package br.ifmg.academia_2026.security;

import br.ifmg.academia_2026.dto.LoginResponseDTO;
import br.ifmg.academia_2026.entities.Role;
import br.ifmg.academia_2026.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class JwtService {

    @Autowired
    private JwtEncoder jwtEncoder;

    @Value("${security.jwt.duration}")
    private Long jwtDurationSeconds;

    public LoginResponseDTO generateToken(Usuario usuario) {
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(jwtDurationSeconds);
        List<String> authorities = usuario.getPerfis().stream().map(Role::getAuthority).toList();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("academia_2026")
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(usuario.getEmail())
                .claim("nome", usuario.getNome())
                .claim("authorities", authorities)
                .build();

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();

        return new LoginResponseDTO(token, expiresAt, usuario.getEmail(), authorities);
    }
}
