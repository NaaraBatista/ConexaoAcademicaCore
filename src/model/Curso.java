package model;

public class Curso {
    private int id;
    private String nome;
    private int cargaHoraria;
    private String modalidade;
    private String instituicao;
    private String localizacao; // ADICIONADO

    // Construtor completo
    public Curso(String nome, int cargaHoraria, String modalidade, String instituicao, String localizacao) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.modalidade = modalidade;
        this.instituicao = instituicao;
        this.localizacao = localizacao;
    }

    // Construtor simples (apenas nome)
    public Curso(String nome) {
        this.nome = nome;
    }

    // Construtor vazio
    public Curso() {}

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getCargaHoraria() { return cargaHoraria; }
    public String getModalidade() { return modalidade; }
    public String getInstituicao() { return instituicao; }
    public String getLocalizacao() { return localizacao; } // ADICIONADO

    // Setters
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }
    public void setInstituicao(String instituicao) { this.instituicao = instituicao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; } // ADICIONADO

    @Override
    public String toString() {
        return "Curso: " + nome +
               " | " + cargaHoraria + "h" +
               " | " + modalidade +
               " | Instituição: " + instituicao +
               " | Localização: " + localizacao;
    }

    public String getDetalhes() {
        return nome +
               "\nCarga Horária: " + cargaHoraria + "h" +
               "\nModalidade: " + modalidade +
               "\nInstituição: " + instituicao +
               "\nLocalização: " + localizacao;
    }
}