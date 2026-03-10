package com.aprendendoLombok.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aprendendoLombok.entities.Usuario;
import com.aprendendoLombok.repository.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;
	private UsuarioRepository UsuarioRepository;

	@Autowired
	public UsuarioService (UsuarioRepository usuarioRepository) {
	this.UsuarioRepository = usuarioRepository;
	}

	public List<UsuarioRepository> buscaTodosUsuarios() {
		return usuarioRepository.findAll();
	}

	public Usuario buscaUsuariold (Long id) {
	Optional <Usuario> Usuario usuarioRepository.findById(id);
	return Usuario.orElse (null);
	}

	public Usuario salvaUsuario(Usuario Usuario) {
		return usuarioRepository.saveAll(Usuario);
	}

	public Usuario alterarUsuario(Long id, Usuario alterarU) {
		Optional<com.aprendendoLombok.repository.UsuarioRepository> existeUsuario = usuarioRepository.findById(id);
		if (existeUsuario.isPresent()) {
			alterarU.setId(id);
			return usuarioRepository.saveAll(alterarU);
		}
		return null;
	}

	public boolean apagarUsuario(Long id) {
		Optional<com.aprendendoLombok.repository.UsuarioRepository> existeUsuario = usuarioRepository.findById(id);
		if (existeUsuario.isPresent()) {
			usuarioRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
