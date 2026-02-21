package service;

import dao.UsuarioDAO;
import model.Usuario;

public class LoginService {

    private UsuarioDAO usuarioDAO;

    public LoginService(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    public Usuario autenticar(String email, String senha) {
        Usuario usuario = usuarioDAO.buscarPorEmail(email);

        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        if (!usuario.getSenha().equals(senha)) {
            throw new IllegalArgumentException("Senha incorreta");
        }

        return usuario;
    }
}