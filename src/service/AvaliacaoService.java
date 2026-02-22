package service;

import dao.AvaliacaoDAO;
import model.Avaliacao;
import model.Curso;
import model.Usuario;
import java.util.List;

public class AvaliacaoService {

    private AvaliacaoDAO avaliacaoDAO;

    public AvaliacaoService(AvaliacaoDAO avaliacaoDAO) {
        this.avaliacaoDAO = avaliacaoDAO;
    }

    public void avaliarCurso(Curso curso, Usuario autor, int nota, String comentario) {

        if (autor == null) {
            throw new IllegalArgumentException("Usuário não autenticado");
        }

        Avaliacao avaliacao = new Avaliacao(nota, comentario, curso, autor.getNome());
        avaliacaoDAO.salvar(avaliacao);
    }

    public List<Avaliacao> listarAvaliacoes() {
        return avaliacaoDAO.listarTodas();
    }

    // ⭐ MÉTODO PARA TESTE UNITÁRIO
    public double calcularMediaNotas(double n1, double n2) {
        return (n1 + n2) / 2;
    }
}