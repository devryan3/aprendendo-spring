package _ryandev.com.aprendendospring.business;

import _ryandev.com.aprendendospring.exceptions.ConflictEception;
import _ryandev.com.aprendendospring.exceptions.ResouseNotFoundException;
import _ryandev.com.aprendendospring.infrastructure.entitys.Usuario;
import _ryandev.com.aprendendospring.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {


    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario salvarUsuario(Usuario usuario) {
        try {
            emailExite(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);
        } catch (ConflictEception e) {
            throw new ConflictEception("Email já cadastrado", e.getCause());
        }
    }

    public void emailExite(String email) {
        try {
            boolean exite = verificarEmailExistente(email);
            if (exite) {
                throw new RuntimeException("Email já cadastrado" + email);
            }
        }catch (ConflictEception e){
            throw new ConflictEception("Email já cadastrado" + e.getCause());
        }
    }

    public boolean verificarEmailExistente(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return (Usuario) usuarioRepository.findByEmail(email).orElseThrow(
                () -> new ResouseNotFoundException("Email não encontrado" + email));
    }
    public void deletaUsuarioPorEmail(String email) {
        usuarioRepository.deleteByEmail(email);
    }

}
