package br.ifmg.academia_2026.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.hateoas.RepresentationModel;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class LoginResponseDTO extends RepresentationModel<LoginResponseDTO> {

    @Schema(example = "eyJhbGciOiJIUzI1NiJ9...")
    private String accessToken;

    @Schema(example = "Bearer")
    private String tokenType = "Bearer";

    private Instant expiresAt;

    @Schema(example = "admin@academia.com")
    private String email;

    private List<String> roles = new ArrayList<>();

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String accessToken, Instant expiresAt, String email, List<String> roles) {
        this.accessToken = accessToken;
        this.expiresAt = expiresAt;
        this.email = email;
        this.roles = roles;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
