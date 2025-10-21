public class Estudante {
private int id;
private String nome;

public Estudante(int id, String nome) {
    setId(id);
    setNome(nome);
}
    public int getId () {
        return id;
    }
    public void setId ( int id) {
        if (id < 0) {
            throw new IllegalArgumentException("O id não pode ser menor que zero");
        }
        this.id = id;
    }
    public String getNome () {
        return nome;
    }
    public void setNome (String nome){
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome;
    }
}




