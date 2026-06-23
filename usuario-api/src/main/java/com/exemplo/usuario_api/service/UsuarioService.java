package com.exemplo.usuario_api.service;

import com.exemplo.usuario_api.model.Usuario;
import com.exemplo.usuario_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    // CREATE
    public Usuario criar(Usuario usuario) {
        if (repository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("Email já cadastrado!");
        }
        return repository.save(usuario);
    }

    // READ ALL
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    // READ BY ID
    public Optional<Usuario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // UPDATE
    public Usuario atualizar(Long id, Usuario usuarioAtualizado) {
        Usuario usuario = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        usuario.setNome(usuarioAtualizado.getNome());
        usuario.setEmail(usuarioAtualizado.getEmail());
        usuario.setDataNascimento(usuarioAtualizado.getDataNascimento());

        return repository.save(usuario);
    }

    // DELETE
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado!");
        }
        repository.deleteById(id);
    }
}
