package br.com.agenda;

public class Usuario {
    private long id;
    private String nome;
    private String email;
    private String senha;
    private String palavraSeguranca;

    public Usuario() {
    }

    public Usuario(String nome, String email, String senha) {
        this.id = 0;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public Usuario(String nome, String email, String senha, String palavraSeguranca) {
        this.id = 0;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.palavraSeguranca = palavraSeguranca;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPalavraSeguranca() {
        return palavraSeguranca;
    }

    public void setPalavraSeguranca(String palavraSeguranca) {
        this.palavraSeguranca = palavraSeguranca;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
