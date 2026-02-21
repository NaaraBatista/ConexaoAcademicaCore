package service;

import dao.InstituicaoDAO;
import model.Instituicao;
import java.util.List;

public class InstituicaoService {

    private InstituicaoDAO instituicaoDAO;

    public InstituicaoService(InstituicaoDAO instituicaoDAO) {
        this.instituicaoDAO = instituicaoDAO;
    }

    public void cadastrarInstituicao(Instituicao inst) {
        instituicaoDAO.salvar(inst);
    }

    public List<Instituicao> listarInstituicoes() {
        return instituicaoDAO.listarTodas();
    }

    public Instituicao buscarPorNome(String nome) {
        return instituicaoDAO.buscarPorNome(nome);
    }
}
