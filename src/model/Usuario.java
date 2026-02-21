package model;

public class Usuario {

    private int id;
    private String nome;
    private String email;
    private String senha;   // ADICIONADO
    private String perfil;

    // Construtor completo
    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = "Aluno"; // ou outro padrão, se quiser
    }

    // Construtor vazio
    public Usuario() {}

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }   // ADICIONADO
    public String getPerfil() { return perfil; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setSenha(String senha) { this.senha = senha; } // ADICIONADO
    public void setPerfil(String perfil) { this.perfil = perfil; }

    @Override
    public String toString() {
        return "Usuário: " + nome + " | Email: " + email + " | Perfil: " + perfil;
    }
}