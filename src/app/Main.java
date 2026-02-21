package app;

import dao.*;
import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        // DAOs
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        InstituicaoDAO instDAO = new InstituicaoDAO();
        CursoDAO cursoDAO = new CursoDAO();
        AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();

        // Services
        UsuarioService usuarioService = new UsuarioService(usuarioDAO);
        LoginService loginService = new LoginService(usuarioDAO);
        InstituicaoService instService = new InstituicaoService(instDAO);
        CursoService cursoService = new CursoService(cursoDAO);
        AvaliacaoService avaliacaoService = new AvaliacaoService(avaliacaoDAO);

        System.out.println("=== TESTE DO SISTEMA CONEXÃO ACADÊMICA ===\n");

        // 1. Cadastrar Instituições
        Instituicao inst1 = new Instituicao("UFF", "Pública", "Niterói");
        Instituicao inst2 = new Instituicao("Estácio", "Privada", "Rio de Janeiro");

        instService.cadastrarInstituicao(inst1);
        instService.cadastrarInstituicao(inst2);

        // 2. Cadastrar Cursos
        Curso curso1 = new Curso("Sistemas de Informação", 3200, "Presencial", "UFF", "Niterói");
        Curso curso2 = new Curso("Engenharia de Software", 3600, "EAD", "Estácio", "Rio de Janeiro");

        cursoService.cadastrarCurso(curso1);
        cursoService.cadastrarCurso(curso2);

        // 3. Cadastrar Usuário
        Usuario u = new Usuario("Naara", "naara@email.com", "123");
        usuarioService.cadastrarUsuario(u);

        // 4. Login
        try {
            Usuario logado = loginService.autenticar("naara@email.com", "123");
            System.out.println("Login OK: " + logado.getNome());
        } catch (Exception e) {
            System.out.println("Erro no login: " + e.getMessage());
        }

        // 5. Avaliar Curso
        avaliacaoService.avaliarCurso(curso1, u, 5, "Curso excelente!");

        // 6. Listar Cursos
        System.out.println("\n=== CURSOS CADASTRADOS ===");
        for (Curso c : cursoService.listarCursos()) {
            System.out.println(c);
        }

        // 7. Listar Avaliações
        System.out.println("\n=== AVALIAÇÕES ===");
        for (Avaliacao a : avaliacaoService.listarAvaliacoes()) {
            System.out.println(a);
        }

        System.out.println("\n=== FIM DOS TESTES ===");
    }
}