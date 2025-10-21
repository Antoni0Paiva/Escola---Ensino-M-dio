import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        ListaEstudantes listaEstudantes = new ListaEstudantes();
        listaEstudantes.adicionarEstudante(new Estudante(1, "Ana"));
        listaEstudantes.adicionarEstudante(new Estudante(2, "Bruno"));
        listaEstudantes.adicionarEstudante(new Estudante(3, "Carla"));
        listaEstudantes.adicionarEstudante(new Estudante(4, "Diego"));
        listaEstudantes.adicionarEstudante(new Estudante(5, "Elisa"));
        listaEstudantes.adicionarEstudante(new Estudante(6, "Felipe"));
        listaEstudantes.adicionarEstudante(new Estudante(7, "Gabriela"));
        listaEstudantes.adicionarEstudante(new Estudante(8, "Hugo"));
        listaEstudantes.adicionarEstudante(new Estudante(9, "Isabela"));
        listaEstudantes.adicionarEstudante(new Estudante(10, "João"));
        listaEstudantes.adicionarEstudante(new Estudante(11, "Karen"));
        listaEstudantes.adicionarEstudante(new Estudante(12, "Luis"));
        listaEstudantes.adicionarEstudante(new Estudante(13, "Maria"));
        listaEstudantes.adicionarEstudante(new Estudante(14, "Nicolas"));
        listaEstudantes.adicionarEstudante(new Estudante(15, "Olivia"));

        CadastroDisciplinas conjuntoDisciplinas = new CadastroDisciplinas();

        Disciplina mat = new Disciplina("MAT101", "Matemática");
        Disciplina prg = new Disciplina("PRG201", "Programação");
        Disciplina bd = new Disciplina("BD301", "Banco de Dados");
        Disciplina edf = new Disciplina("EDF110", "Educação Física");
        Disciplina fis = new Disciplina("FIS102", "Física");
        Disciplina qui = new Disciplina("QUI103", "Química");
        Disciplina his = new Disciplina("HIS104", "História");
        Disciplina por = new Disciplina("POR105", "Português");
        Disciplina ing = new Disciplina("ING106", "Inglês");

        conjuntoDisciplinas.adicionarDisciplina(mat);
        conjuntoDisciplinas.adicionarDisciplina(prg);
        conjuntoDisciplinas.adicionarDisciplina(bd);
        conjuntoDisciplinas.adicionarDisciplina(edf);
        conjuntoDisciplinas.adicionarDisciplina(fis);
        conjuntoDisciplinas.adicionarDisciplina(qui);
        conjuntoDisciplinas.adicionarDisciplina(his);
        conjuntoDisciplinas.adicionarDisciplina(por);
        conjuntoDisciplinas.adicionarDisciplina(ing);
        conjuntoDisciplinas.adicionarDisciplina(mat);

        HistoricoNotas historico = new HistoricoNotas();

        historico.adicionarMatricula(1, "MAT101", 8.5);
        historico.adicionarMatricula(1, "PRG201", 9.0);
        historico.adicionarMatricula(1, "PRG201", 7.0);

        historico.adicionarMatricula(2, "MAT101", 5.0);

        historico.adicionarMatricula(3, "BD301", 6.5);
        historico.adicionarMatricula(3, "MAT101", 7.5);

        historico.adicionarMatricula(4, "PRG201", 8.0);

        historico.adicionarMatricula(5, "EDF110", 10.0);

        historico.adicionarMatricula(6, "MAT101", 9.0);
        historico.adicionarMatricula(6, "FIS102", 8.0);

        historico.adicionarMatricula(7, "PRG201", 6.0);
        historico.adicionarMatricula(7, "QUI103", 7.5);

        historico.adicionarMatricula(8, "HIS104", 5.5);
        historico.adicionarMatricula(8, "ING106", 6.0);

        historico.adicionarMatricula(9, "MAT101", 10.0);
        historico.adicionarMatricula(9, "PRG201", 9.5);

        historico.adicionarMatricula(10, "BD301", 4.0);
        historico.adicionarMatricula(10, "EDF110", 7.0);

        historico.adicionarMatricula(11, "HIS104", 8.0);

        historico.adicionarMatricula(12, "QUI103", 6.5);
        historico.adicionarMatricula(12, "MAT101", 7.0);

        historico.adicionarMatricula(13, "PRG201", 8.5);

        historico.adicionarMatricula(14, "ING106", 9.0);
        historico.adicionarMatricula(14, "MAT101", 7.5);

        historico.adicionarMatricula(15, "FIS102", 10.0);
        historico.adicionarMatricula(15, "EDF110", 8.5);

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
        if (conjuntoDisciplinas.getTentativasDuplicadas() > 0) {
            System.out.println("   " + conjuntoDisciplinas.getTentativasDuplicadas() +
                    " tentativa(s) de adicionar disciplinas duplicadas foram ignoradas pelo Set");
        } else {
            System.out.println("   Nenhuma tentativa de duplicata detectada");
        }
        System.out.println("   Total de disciplinas únicas: " + disciplinas.size());
        System.out.println();

        System.out.println("========================================");
        System.out.println("FIM DO PROGRAMA");
        System.out.println("========================================");

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("output.txt"));

            writer.println("========================================");
            writer.println("SISTEMA DE GESTÃO ACADÊMICA");
            writer.println("========================================\n");

            writer.println("--- 2. ESTUDANTES ORDENADOS POR NOME ---");
            List<Estudante> estudantes = listaEstudantes.listaEstudante;
            for (Estudante e : estudantes) {
                writer.println("ID: " + e.getId() + " - Nome: " + e.getNome());
            }
            writer.println();

            writer.println("--- 3. DISCIPLINAS (ORDEM DE INSERÇÃO) ---");
            for (Disciplina d : disciplinas) {
                writer.println("Código: " + d.getCodigo() + " - Nome: " + d.getNome());
            }
            writer.println();

            writer.println("--- 4. DISCIPLINAS E NOTAS POR ESTUDANTE ---");
            for (Estudante e : estudantes) {
                writer.println("\n" + e.getNome() + " (ID: " + e.getId() + "):");
                List<Matricula> matriculas = historico.obterMatriculas(e.getId());

                if (matriculas.isEmpty()) {
                    writer.println("  Sem matrículas");
                } else {
                    for (Matricula m : matriculas) {
                        writer.println("  - " + m.getCodigoDisciplina() + ": " + m.getNota());
                    }
                }
            }
            writer.println();

            writer.println("\n========================================");
            writer.println("--- 5. RELATÓRIOS ---");
            writer.println("========================================\n");

            writer.println("a) ALUNOS COM MÉDIA ≥ 8.0:");
            for (Estudante e : estudantes) {
                double media = historico.mediaDoEstudante(e.getId());
                if (media >= 8.0) {
                    writer.printf("   %s - Média: %.2f\n", e.getNome(), media);
                }
            }
            writer.println();

            writer.println("b) DISCIPLINAS COM MÉDIA < 6.0:");
            for (Disciplina d : disciplinas) {
                double media = historico.mediaDaDisciplina(d.getCodigo());
                if (media < 6.0 && media > 0) {
                    writer.printf("   %s (%s) - Média: %.2f\n",
                            d.getNome(), d.getCodigo(), media);
                }
            }
            writer.println();

            writer.println("c) DUPLICATAS DE DISCIPLINAS DETECTADAS:");
            if (conjuntoDisciplinas.getTentativasDuplicadas() > 0) {
                writer.println("   " + conjuntoDisciplinas.getTentativasDuplicadas() +
                        " tentativa(s) de adicionar disciplinas duplicadas foram ignoradas pelo Set");
            } else {
                writer.println("   Nenhuma tentativa de duplicata detectada");
            }
            writer.println("   Total de disciplinas únicas: " + disciplinas.size());
            writer.println();

            writer.println("========================================");
            writer.println("FIM DO PROGRAMA");
            writer.println("========================================");

            writer.close();

            System.out.println("\n Arquivo 'output.txt' gerado com sucesso!");

        } catch (IOException ex) {
            System.out.println(" Erro ao criar arquivo: " + ex.getMessage());
        }
    }
}