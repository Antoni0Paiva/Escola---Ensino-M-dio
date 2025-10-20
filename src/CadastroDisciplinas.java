import java.util.LinkedHashSet;
import java.util.Set;

public class CadastroDisciplinas {
    Set<Disciplina> cadastroDisciplina = new LinkedHashSet<>();

    public void adicionarDisciplina(Disciplina d){
        cadastroDisciplina.add(d);
    }
    public void removerDisciplina(String codigo){
        cadastroDisciplina.removeIf(d -> d.getCodigo().equals(codigo));
    }
    public boolean verificarDisciplina(String codigo){
        for(Disciplina d : cadastroDisciplina){
            if(d.getCodigo().equals(codigo)){
                return true;
            }
        }
        return false;
    }
    public Set<Disciplina> obterTodasDisciplinas(){
        return cadastroDisciplina;
    }
}
