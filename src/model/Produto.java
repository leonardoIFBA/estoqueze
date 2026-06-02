package model;

public class Produto {
    private int id;
    private String nome;
    private int qtde;

    public Produto(){}

    public Produto(String nome, int qtde) {
        this.nome = nome;
        this.qtde = qtde;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getQtde() {
        return qtde;
    }
    public void setQtde(int qtde) {
        this.qtde = qtde;
    }

    @Override
    public String toString() {
        return "Produto [id=" + id + ", nome=" + nome + ", qtde=" + qtde + "]";
    }

    
    
}
