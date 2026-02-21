package dao;

import java.util.ArrayList;
import java.util.List;
import model.Curso;

public class CursoDAO {

    private List<Curso> cursos = new ArrayList<>();

    public void salvar(Curso curso) {
        cursos.add(curso);
    }

    public List<Curso> listarTodos() {
        return cursos;
    }

    public Curso buscarPorNome(String nome) {
        for (Curso c : cursos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }
}