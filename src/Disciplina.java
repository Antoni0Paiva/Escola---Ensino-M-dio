import java.util.Objects;

public class Disciplina {
    private String codigo;
    private String nome;

    public Disciplina(String codigo, String nome){
        setCodigo(codigo);
        setNome(nome);
    }

    public String getCodigo(){
        return codigo;
    }
    public void setCodigo(String codigo){
        if(codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("O código não pode ser vazio.");
        }
        this.codigo = codigo;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        if(nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Disciplina other = (Disciplina) obj;
        return Objects.equals(codigo, other.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
