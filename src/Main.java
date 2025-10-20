import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        ListaEstudantes listaEstudantes = new ListaEstudantes();
        listaEstudantes.adicionarEstudante(new Estudante(1, "Antonio Eduardo"));
        listaEstudantes.adicionarEstudante(new Estudante(2, "Maria Clara"));
        listaEstudantes.adicionarEstudante(new Estudante(3, "Ana Oliveira"));
        listaEstudantes.adicionarEstudante(new Estudante(4, "Paulo Jorge"));
        listaEstudantes.adicionarEstudante(new Estudante(5, "Vitor Pereira"));

        CadastroDisciplinas conjuntoDisciplinas = new CadastroDisciplinas();

        Disciplina mat = new Disciplina("MAT101", "Matemática");
        Disciplina bdd = new Disciplina("BD201", "Banco de Dados");
        Disciplina qui = new Disciplina("QUI301", "Química");
        Disciplina bio = new Disciplina("BIO401", "Biologia");

        conjuntoDisciplinas.adicionarDisciplina(mat);
        conjuntoDisciplinas.adicionarDisciplina(bdd);
        conjuntoDisciplinas.adicionarDisciplina(qui);
        conjuntoDisciplinas.adicionarDisciplina(bio);
        conjuntoDisciplinas.adicionarDisciplina(mat);

        HistoricoNotas historico = new HistoricoNotas();
        historico.adicionarMatricula(1, "MAT101", 9.0);
        historico.adicionarMatricula(1, "BDD201", 8.5);
        historico.adicionarMatricula(1, "QUI301", 7.5);

        historico.adicionarMatricula(2, "MAT101", 6.0);
        historico.adicionarMatricula(2, "BDD201", 5.5);
        historico.adicionarMatricula(2, "BIO401", 7.0);

        historico.adicionarMatricula(3, "MAT101", 8.0);
        historico.adicionarMatricula(3, "QUI301", 9.0);
        historico.adicionarMatricula(3, "BIO401", 8.5);

        historico.adicionarMatricula(4, "BDD201", 4.0);
        historico.adicionarMatricula(4, "QUI301", 5.0);
        historico.adicionarMatricula(4, "BIO401", 5.5);

        historico.adicionarMatricula(5, "MAT101", 9.5);
        historico.adicionarMatricula(5, "BDD201", 9.0);
        historico.adicionarMatricula(5, "QUI301", 8.5);
        historico.adicionarMatricula(5, "BIO401", 9.0);

        System.out.println("========================================");
        System.out.println("SISTEMA DE GESTÃO ACADÊMICA");
        System.out.println("========================================\n");

        System.out.println("--- 2. ESTUDANTES ORDENADOS POR NOME ---");
        listaEstudantes.ordenarEstudantesPorNome();
        for (Estudante e : listaEstudantes.listaEstudante) {
            System.out.println("ID: " + e.getId() + " - Nome: " + e.getNome());
        }
        System.out.println();

        System.out.println("--- 3. DISCIPLINAS (ORDEM DE INSERÇÃO) ---");
        Set<Disciplina> disciplinas = conjuntoDisciplinas.obterTodasDisciplinas();
        for (Disciplina d : disciplinas) {
            System.out.println("Código: " + d.getCodigo() + " - Nome: " + d.getNome());
        }
        System.out.println();

        System.out.println("--- 4. DISCIPLINAS E NOTAS POR ESTUDANTE ---");
        for (Estudante e : listaEstudantes.listaEstudante) {
            System.out.println("\n" + e.getNome() + " (ID: " + e.getId() + "):");
            List<Matricula> matriculas = historico.obterMatriculas(e.getId());

            if (matriculas.isEmpty()) {
                System.out.println("  Sem matrículas");
            } else {
                for (Matricula m : matriculas) {
                    System.out.println("  - " + m.getCodigoDisciplina() + ": " + m.getNota());
                }

            }
        }
        System.out.println();
        System.out.println("\n========================================");
        System.out.println("--- 5. RELATÓRIOS ---");
        System.out.println("========================================\n");

        System.out.println("a) ALUNOS COM MÉDIA ≥ 8.0:");
        for (Estudante e : listaEstudantes.listaEstudante) {
            double media = historico.mediaDoEstudante(e.getId());
            if (media >= 8.0) {
                System.out.printf("   %s - Média: %.2f\n", e.getNome(), media);
            }
        }
        System.out.println();

        System.out.println("b) DISCIPLINAS COM MÉDIA < 6.0:");
        for (Disciplina d : disciplinas) {
            double media = historico.mediaDaDisciplina(d.getCodigo());
            if (media < 6.0 && media > 0) {
                System.out.printf("   %s (%s) - Média: %.2f\n",
                        d.getNome(), d.getCodigo(), media);
            }
        }
        System.out.println();

        System.out.println("c) DUPLICATAS DE DISCIPLINAS DETECTADAS:");
        System.out.println("   O Set automaticamente ignorou a tentativa de adicionar");
        System.out.println("   'Matemática (MAT101)' novamente.");
        System.out.println("   Total de disciplinas únicas: " + disciplinas.size());
        System.out.println();

        System.out.println("========================================");
        System.out.println("FIM DO PROGRAMA");
        System.out.println("========================================");
    }
}
