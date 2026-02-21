package dao;

import java.util.ArrayList;
import java.util.List;
import model.Instituicao;

public class InstituicaoDAO {

    private List<Instituicao> instituicoes = new ArrayList<>();

    public void salvar(Instituicao inst) {
        instituicoes.add(inst);
    }

    public List<Instituicao> listarTodas() {
        return instituicoes;
    }

    public Instituicao buscarPorNome(String nome) {
        for (Instituicao i : instituicoes) {
            if (i.getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return null;
    }
}