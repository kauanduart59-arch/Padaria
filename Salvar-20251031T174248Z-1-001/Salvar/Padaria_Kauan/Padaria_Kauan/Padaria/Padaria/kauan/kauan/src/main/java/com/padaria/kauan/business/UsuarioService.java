package com.padaria.kauan.business;

import com.padaria.kauan.infrastructure.entitys.Usuario;
import com.padaria.kauan.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario salvarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com e-mail: " + email));
    }

    public Usuario buscarUsuarioPorId(Integer id) {
        return usuarioRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public void deletarUsuarioPorEmail(String email) {
        Usuario usuario = buscarUsuarioPorEmail(email);
        usuarioRepository.delete(usuario);
    }

    public Usuario atualizarUsuarioPorId(Integer id, Usuario dadosAtualizados) {
        Usuario usuarioExistente = buscarUsuarioPorId(id);

        // Corrigido o método para setar nome e dataNascimento corretamente
        usuarioExistente.setNome(dadosAtualizados.getNome());
        usuarioExistente.setDataNascimento(dadosAtualizados.getDataNascimento());

        usuarioRepository.save(usuarioExistente);
        return usuarioExistente;
    }
}
