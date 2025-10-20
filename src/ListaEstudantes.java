import java.util.ArrayList;
import java.util.List;

public class ListaEstudantes {
    List<Estudante> listaEstudante = new ArrayList<>();

    public void adicionarEstudante(Estudante e) {
        listaEstudante.add(e);
    }

    public void removerEstudantePorId(int id) {
        listaEstudante.removeIf(e -> e.getId() == id);
    }

    public Estudante obterEstudantePorIndice(int indice) {
        if (indice < 0 || indice >= listaEstudante.size()) {
            throw new IllegalArgumentException("Selecione um índice valido. ");
        }
        return listaEstudante.get(indice);
    }

    public List<Estudante> buscarEstudantesPorNome(String substring) {
        List<Estudante> resultados = new ArrayList<>();

        for (Estudante e : listaEstudante) {
            if (e.getNome().toLowerCase().contains(substring.toLowerCase())) {
                resultados.add(e);
            }
        }
        return resultados;
    }
    public void ordenarEstudantesPorNome() {
        listaEstudante.sort((e1,e2)->e1.getNome().compareTo(e2.getNome()));
    }
}
