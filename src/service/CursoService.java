package service;

import dao.CursoDAO;
import model.Curso;
import java.util.List;
import java.util.stream.Collectors;

public class CursoService {

    private CursoDAO cursoDAO;

    public CursoService(CursoDAO cursoDAO) {
        this.cursoDAO = cursoDAO;
    }

    public void cadastrarCurso(Curso curso) {
        cursoDAO.salvar(curso);
    }

    public List<Curso> listarCursos() {
        return cursoDAO.listarTodos();
    }

    public Curso buscarPorNome(String nome) {
        return cursoDAO.buscarPorNome(nome);
    }

    public List<Curso> filtrar(String modalidade, String instituicao, String localizacao) {
        return cursoDAO.listarTodos().stream()
                .filter(c -> modalidade == null || c.getModalidade().equalsIgnoreCase(modalidade))
                .filter(c -> instituicao == null || c.getInstituicao().equalsIgnoreCase(instituicao))
                .filter(c -> localizacao == null || c.getLocalizacao().equalsIgnoreCase(localizacao))
                .collect(Collectors.toList());
    }
}
