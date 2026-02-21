package dao;

import java.util.ArrayList;
import java.util.List;
import model.Avaliacao;

public class AvaliacaoDAO {

    private List<Avaliacao> avaliacoes = new ArrayList<>();

    public void salvar(Avaliacao avaliacao) {
        avaliacoes.add(avaliacao);
    }

    public List<Avaliacao> listarTodas() {
        return avaliacoes;
    }
}