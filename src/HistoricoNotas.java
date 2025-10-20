import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HistoricoNotas {
    Map<Integer, List<Matricula>> historico = new HashMap<>();

    public void adicionarMatricula(int idEstudante, String codigoDisciplina, double nota) {
        if (!historico.containsKey(idEstudante)) {
            historico.put(idEstudante, new ArrayList<>());
        }
        List<Matricula> matriculas = historico.get(idEstudante);

        Matricula novaMatricula = new Matricula(idEstudante, codigoDisciplina, nota);
        matriculas.add(novaMatricula);
    }

    public List<Matricula> obterMatriculas(int idEstudante) {
        return historico.getOrDefault(idEstudante, new ArrayList<>());
    }

    public Optional<Double> obterNota(int idEstudante, String codigoDisciplina) {
        List<Matricula> matriculas = historico.get(idEstudante);

        if (matriculas == null) {
            return Optional.empty();
        }

        for (Matricula m : matriculas) {
            if (m.getCodigoDisciplina().equals(codigoDisciplina)) {
                return Optional.of(m.getNota());
            }
        }

        return Optional.empty();
    }

    public void removerMatricula(int idEstudante, String codigoDisciplina) {
        List<Matricula> matriculas = historico.get(idEstudante);

        if (matriculas != null) {
            matriculas.removeIf(m -> m.getCodigoDisciplina().equals(codigoDisciplina));
        }
    }

    public double mediaDoEstudante(int idEstudante) {
        List<Matricula> matriculas = historico.get(idEstudante);

        if (matriculas == null || matriculas.isEmpty()) {
            return 0.0;
        }

        double soma = 0.0;
        for (Matricula m : matriculas) {
            soma += m.getNota();
        }

        return soma / matriculas.size();
    }

    public double mediaDaDisciplina(String codigoDisciplina) {
        double soma = 0.0;
        int contador = 0;

        for (List<Matricula> matriculas : historico.values()) {
            for (Matricula m : matriculas) {
                if (m.getCodigoDisciplina().equals(codigoDisciplina)) {
                    soma += m.getNota();
                    contador++;
                }
            }
        }

        if (contador == 0) {
            return 0.0;
        }

        return soma / contador;
    }

    public List<Integer> topNEstudantesPorMedia(int N) {
        List<Map.Entry<Integer, Double>> estudantesComMedia = new ArrayList<>();

        for (Integer idEstudante : historico.keySet()) {
            double media = mediaDoEstudante(idEstudante);
            estudantesComMedia.add(Map.entry(idEstudante, media));
        }
        estudantesComMedia.sort((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()));

        List<Integer> resultado = new ArrayList<>();
        for (int i = 0; i < Math.min(N, estudantesComMedia.size()); i++) {
            resultado.add(estudantesComMedia.get(i).getKey());
        }

        return resultado;
    }
}
