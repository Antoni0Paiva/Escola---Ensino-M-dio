**README — Sistema de Gestão Acadêmica**

**Autor: Antonio Eduardo Paiva**

**_Breve Descrição do Projeto:_**

Este projeto consiste em um sistema de gestão acadêmica desenvolvido em Java, criado para automatizar o controle de estudantes, disciplinas e notas em uma escola de ensino médio. Como estagiário contratado pela direção, o objetivo foi desenvolver um programa eficiente que utilize as coleções da linguagem Java para gerenciar essas informações.
O repositório contém uma implementação simples e didática que cobre:

- Cadastro e listagem de estudantes;

- Cadastro de disciplinas (com tratamento de duplicatas);

- Registro de matrículas (disciplina + nota) por estudante;

- Relatórios (médias por aluno, médias por disciplina, detecção de duplicatas);

- Geração de output.txt com o mesmo conteúdo exibido em tela.

**_Justificativa das Escolhas de Coleções (List, Set e Map) e Suas Implementações:_**


List (ArrayList): Utilizada na classe ListaEstudantes para armazenar uma lista ordenável de estudantes, permitindo operações como adicionar, remover e buscar por nome. A escolha do ArrayList foi baseada em sua flexibilidade e desempenho para acesso e iteração, além de suportar ordenação com o método sort.

Set (LinkedHashSet): Implementada na classe CadastroDisciplinas para garantir que não haja duplicatas de disciplinas, preservando a ordem de inserção. O LinkedHashSet foi escolhido por manter a ordem de inserção e evitar redundâncias, como no caso da tentativa de adicionar "Matemática (MAT101)" mais de uma vez.

Map (HashMap): Usada na classe HistoricoNotas para mapear IDs de estudantes a listas de matrículas, permitindo um acesso eficiente por chave (ID do estudante). O HashMap foi selecionado por sua performance O(1) em operações de busca e inserção, sendo ideal para gerenciar múltiplas matrículas por estudante.

**_Como Executar o Programa:_**

**Requisitos:**

- Java 11+ (funciona em Java 8 também, mas recomenda-se 11 ou superior).

- JDK instalado e variáveis de ambiente (java, javac) configuradas.

- Clone o repositório: git clone https://github.com/Antoni0Paiva/EscolaEnsinoMedio.git

**Pelo terminal (linha de comando):**

- Posicione-se na pasta que contém a pasta src/ (ou onde estejam os arquivos .java).

- Compile todos os arquivos .java:

``javac src/*.java``

- Ou, se os arquivos estiverem no diretório atual:

``javac *.java``

- Execute a classe Main (ajuste o classpath se compilou dentro de src):

``java -cp src Main``

- Ou, se compilou no diretório atual:

``java Main``

- Ao rodar, o programa imprime os relatórios no console e cria um arquivo output.txt no diretório atual com o mesmo conteúdo.

**No IntelliJ IDEA (ou outra IDE)**

- Crie um novo projeto Java (ou importe o diretório).

- Coloque os arquivos .java em src/ (ou marque a pasta com código fonte).

- Configure o SDK (Java 11+).

- Execute a classe Main clicando com o botão direito → Run 'Main'.

- O output.txt será criado no diretório de trabalho do projeto (normalmente a raiz do projeto).
  
**_Comentário sobre Qualquer Desafio Encontrado:_**

Durante o desenvolvimento, um desafio inicial foi garantir a consistência dos dados, especialmente ao lidar com a validação de entradas (como IDs, nomes e notas). A implementação de exceções personalizadas nas classes Estudante, Disciplina e Matricula ajudou a resolver isso. Outro ponto foi a gestão de duplicatas em disciplinas, que foi facilmente contornada com o uso do LinkedHashSet. Além disso, a geração do arquivo output.txt exigiu tratamento de exceções de I/O, o que foi implementado com try-catch para evitar falhas no processo de escrita.
