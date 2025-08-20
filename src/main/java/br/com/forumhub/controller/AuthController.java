package br.com.forumhub.controller;
import br.com.forumhub.dto.LoginDTO;
import br.com.forumhub.model.Usuario;
import br.com.forumhub.repository.UsuarioRepository;
import br.com.forumhub.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final TokenService tokenService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(UsuarioRepository usuarioRepository, TokenService tokenService) {
        this.usuarioRepository = usuarioRepository;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity<String> autenticar(@RequestBody @Valid LoginDTO dto) {
        Usuario usuario = usuarioRepository.findByLogin(dto.login())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(dto.senha(), usuario.getSenha())) {
            return ResponseEntity.status(401).body("Senha inválida");
        }

        String token = tokenService.gerarToken(usuario.getLogin());
        return ResponseEntity.ok(token);
    }
}
