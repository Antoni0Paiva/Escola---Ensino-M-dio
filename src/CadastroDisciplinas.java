import java.util.LinkedHashSet;
import java.util.Set;

public class CadastroDisciplinas {
    Set<Disciplina> cadastroDisciplina = new LinkedHashSet<>();
    private int tentativasDuplicadas = 0;

    public boolean adicionarDisciplina(Disciplina d){
        boolean adicionou = cadastroDisciplina.add(d);
        if (!adicionou) {
            tentativasDuplicadas++;
        }
        return adicionou;
    }

    public int getTentativasDuplicadas() {
        return tentativasDuplicadas;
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