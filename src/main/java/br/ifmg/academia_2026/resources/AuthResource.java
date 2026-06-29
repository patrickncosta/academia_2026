package br.ifmg.academia_2026.resources;

import br.ifmg.academia_2026.dto.LoginRequestDTO;
import br.ifmg.academia_2026.dto.LoginResponseDTO;
import br.ifmg.academia_2026.dto.UsuarioRequestDTO;
import br.ifmg.academia_2026.dto.UsuarioResponseDTO;
import br.ifmg.academia_2026.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticacao", description = "Cadastro, login e emissao de JWT")
public class AuthResource {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Cadastrar usuario", responses = {
            @ApiResponse(description = "Usuario criado", responseCode = "201"),
            @ApiResponse(description = "Email ja cadastrado", responseCode = "400")
    })
    public ResponseEntity<UsuarioResponseDTO> register(@RequestBody @Valid UsuarioRequestDTO dto) {
        UsuarioResponseDTO retorno = authService.register(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/usuarios/{id}")
                .buildAndExpand(retorno.getId())
                .toUri();
        return ResponseEntity.created(location).body(retorno);
    }

    @PostMapping("/login")
    @Operation(summary = "Login com email e senha", responses = {
            @ApiResponse(description = "Login realizado", responseCode = "200"),
            @ApiResponse(description = "Credenciais invalidas", responseCode = "401")
    })
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid LoginRequestDTO dto) {
        LoginResponseDTO retorno = authService.login(dto);
        return ResponseEntity.ok().body(retorno);
    }
}
