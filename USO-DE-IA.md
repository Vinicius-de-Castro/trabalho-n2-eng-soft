# Uso de IA

Registro transparente do uso de assistentes de IA pela equipe (Vinicius Rodrigues, Paulo Diego e Claudemir Vieira), conforme exigido no enunciado.

---

## Fase 1 — Caixa-preta

### 1. Organização inicial do projeto (Vinicius Rodrigues)
- **O que pedimos à IA:** Resumir o enunciado do trabalho, propor uma divisão equilibrada das tarefas para o trio (Vinicius Rodrigues, Paulo Diego e Claudemir Vieira) e criar a estrutura inicial do repositório (templates de `README.md`, `PLANO-DE-TESTES.md`, `DEFEITOS.md`, `USO-DE-IA.md` e classes de teste esqueleto).
- **O que aproveitamos:** A divisão dos 7 métodos em 3 blocos por afinidade de regras, o checklist de Git e os templates dos arquivos Markdown e das 3 classes de teste.
- **O que tivemos de corrigir / validar:** Corrigimos os nomes completos dos integrantes, conferimos se o primeiro commit foi feito apenas com o kit original antes da adição dos templates e validamos as assinaturas contra o Anexo A.

### 2. Testes de `prazoDias`, `limiteEmprestimos` e `dataDevolucao` (Vinicius Rodrigues)
- **O que pedimos à IA:** Derivar as classes de equivalência e valores-limite a partir do Anexo A e escrever os testes JUnit 5 em `PrazoLimiteDevolucaoTest.java` e a documentação correspondente em `PLANO-DE-TESTES.md`.
- **O que aproveitamos:** Os testes parametrizados (`@ParameterizedTest`, `@CsvSource`, `@EnumSource`) cobrindo todos os tipos de usuário, fronteira sábado/domingo/segunda, virada de ano, ano bissexto e entradas nulas.
- **O que tivemos de corrigir / validar:** Validamos cada data e dia da semana no calendário para garantir que os valores esperados refletem exatamente a especificação do Anexo A (sem consultar o `.jar`).

### 3. Testes de `multaCentavos` e `multaTotalCentavos` (Paulo Diego)
- **O que pedimos à IA:** Resumir o que faltava da minha parte no repositório, derivar do Anexo A as classes de equivalência e os valores-limite dos dois métodos, escrever `MultasTest.java` e ajuda para preencher as seções 4 e 5 do `PLANO-DE-TESTES.md` e as falhas em `DEFEITOS.md`, e ajuda para preencher esse doc aqui.
- **O que aproveitamos:** Os testes parametrizados (`@CsvSource`, `@EnumSource`, `@MethodSource`) com as fronteiras de carência (3|4), troca de faixa (10|11 dias cobrados), teto por empréstimo (29|30|31) e teto total (9900|10000|10100), e as partições de tamanho e posição no array.
- **O que tivemos de corrigir / validar:** Após a 1ª execução, a IA apontou que `ALUNO {30,30,30}` passava por coincidência, refiz a conta na mão para confirmar quanto dava, esperado era 5000 + 5000 + 5000 = 15000, limitado a 10000, o sistema ignorando o 1º elemento, devolve 5000 + 5000 = 10000, ou seja, mesmo valor, o esperado 10000 está correto, mas o teste passaria mesmo com o teto total quebrado, então ele sozinho não testava esse teto. Por isso foram acrescentadas as classes V7 (posição do atraso na lista) e VL3 (teto total com 0 na 1ª posição). Conferimos todos os valores esperados recalculando-os a partir do Anexo A (nenhum divergiu). Na revisão, acrescentamos o limite superior do tipo `int` (`Integer.MAX_VALUE`) em `multaCentavos`, que a primeira versão não cobria.

### 4. Testes de `podeEmprestar` e `podeRenovar` (Claudemir Vieira)
- **O que pedimos à IA:** A partir do `README.md` e da especificação do Anexo A no enunciado, derivar as classes de equivalência (válidas e inválidas) e os valores-limite de `podeEmprestar` e `podeRenovar`, implementar os testes JUnit 5 em `EmprestimoERenovacaoTest.java`, preencher as seções 6 e 7 de `PLANO-DE-TESTES.md`, executar a suíte com Maven, registrar todas as falhas encontradas em `DEFEITOS.md` e documentar o uso de IA aqui.
- **O que aproveitamos:** A organização em classes `@Nested` com `@ParameterizedTest`/`@CsvSource`, cobrindo todas as fronteiras de limite de empréstimos (`limite - 1 | limite | limite + 1`), teto de multa (`999 | 1000 | 1001`), limites de renovação por perfil (`VISITANTE`, `ALUNO` 2, `PROFESSOR` 3), extremos de `int` (`Integer.MIN_VALUE`, `Integer.MAX_VALUE`), validações de entradas inválidas inclusive combinadas com condições impeditivas, e o preenchimento estruturado do plano de testes e da tabela de defeitos.
- **O que tivemos de corrigir / validar:** Validamos cada valor esperado diretamente contra o texto do Anexo A (sem descompilar `lib/biblioteca-1.0.jar`). Após a primeira execução dos testes, refinamos os cenários de fronteira em dois pontos: (1) em `podeEmprestar`, ao combinar `possuiAtraso = true` com as fronteiras de multa válida (`0`, `1`, `999`, `1000`), percebemos que `999` retornava `true` enquanto `1000` retornava `false`, evidenciando um defeito adicional na fronteira `< 1000` que ficava mascarado sem atraso pelo defeito do operador lógico `||`; (2) em `podeRenovar`, expandimos os casos de `VISITANTE` para incluir `2` e `3` (além de `0`, `1` e `5`), permitindo observar por caixa-preta que `VISITANTE` seguia exatamente o limite de `ALUNO` (2 renovações). Também conferimos a remoção de imports não utilizados e que arquivos temporários/enunciado não fossem incluídos nos commits.

---

## Fases 2 e 3 — Caixa-branca e TDD

### 5. Caixa-branca de `multaCentavos` (Paulo Diego)
- **O que pedimos à IA:** Escrita dos documentos relativos as fases 2 e 3, um grafo V(G) preliminar, testes para os caminhos do conjunto-base, e a confirmação no código dos defeitos das multas.
- **O que aproveitamos:** Os três testes de caminho no `MultasTest.java`.
- **O que tivemos de corrigir / validar:** A IA tratou o `dias <= 11` como uma regra que falta no código, mas é uma fronteira errada num nó que existe, e corrigimos isso. Trocamos o grafo gerado pela IA por um desenhado no CS Academy, que fica mais simples. Conferimos o V(G) contando as arestas e as regiões do grafo.

### 6. Caixa-branca de `podeRenovar` (Claudemir Vieira)
- **O que pedimos à IA:** Analisar o código-fonte de `podeRenovar` em `RegrasBiblioteca.java` conforme o enunciado da Fase 2 e os slides da Aula 2, desenhar o grafo de fluxo de controle (`docs/grafo-podeRenovar.png`), calcular `V(G)` pelas três fórmulas, montar o conjunto-base de caminhos com um teste JUnit 5 por caminho em `EmprestimoERenovacaoTest.java` e atualizar `CAIXA-BRANCA.md`, `DEFEITOS.md` e `USO-DE-IA.md`.
- **O que aproveitamos:** A modelagem do grafo com nó de saída única (`fim`) reunindo `throw` e `return` para preservar a consistência das três fórmulas de McCabe (`V(G) = 3`), a imagem do grafo em `docs/grafo-podeRenovar.png`, a classe `@Nested` `PodeRenovarCaminhosBaseTest` com os 3 testes do conjunto-base e a confirmação das causas no código-fonte em `DEFEITOS.md`.
- **O que tivemos de corrigir / validar:** Conferimos o grafo contra a convenção do enunciado (operador ternário conta como predicado; `exigirTipo` e `&&` não contam), recalculamos `E − N + 2`, `P + 1` e o número de regiões manualmente, verificamos que os resultados esperados dos 3 novos testes vêm exclusivamente do Anexo A e executamos `mvn test` com JaCoCo para confirmar 100% de instruções (28/28) e ramos (10/10) em `podeRenovar`.

### 7. Caixa-branca de `multaTotalCentavos` e revisão de `dataDevolucao` (Vinicius Rodrigues)
- **O que pedimos à IA:** Analisar `multaTotalCentavos` em `RegrasBiblioteca.java`, gerar o grafo de fluxo de controle (`docs/grafo-multaTotalCentavos.png`), calcular `V(G)` pelas três fórmulas, montar o conjunto-base de caminhos com 1 teste JUnit 5 por caminho, revisar `prazoDias`/`limiteEmprestimos`/`dataDevolucao` e atualizar `CAIXA-BRANCA.md`, `DEFEITOS.md` e `USO-DE-IA.md`.
- **O que aproveitamos:** O grafo planar de 10 nós e 12 arestas com nó de saída única (`fim`), o cálculo de `V(G) = 4` pelas três fórmulas, a classe `MultaTotalCentavosCaminhosBaseTest` com os 4 testes do conjunto-base e a identificação do defeito novo na linha 34 de `dataDevolucao` (`retirada` em vez de `devolucao`).
- **O que tivemos de corrigir / validar:** Ajustamos o posicionamento do rótulo `V (null)` no grafo gerado para evitar sobreposição com a aresta `2->3`, conferimos manualmente as três fórmulas (`12 - 10 + 2 = 4`, `3 + 1 = 4`, `4` regiões), verificamos a data `2026-11-22 + 30 dias = 2026-12-22 (terça)` no calendário e garantimos que todos os valores esperados vêm do Anexo A.

### 8. TDD de `FilaReservas` — R3, R5 e R7 (Claudemir Vieira)
- **O que pedimos à IA:** Ler o `README.md` e o enunciado da Fase 3, planejar os ciclos incrementais de TDD (`[red]`/`[green]`/`[refactor]`) para as regras atribuídas a Claudemir Vieira na branch `tdd/fila-reservas` (R3: professor à frente dos alunos mantendo ordem de chegada; R5: usuário repetido lança `IllegalStateException`; R7: `cancelar(usuario)`), executar cada ciclo validando falha no `[red]` e sucesso no `[green]` com o mínimo de código, e registrar os commits assinados.
- **O que aproveitamos:** A decomposição em 7 ciclos pequenos (`[red]`/`[green]`) onde cada teste falha antes da implementação mínima — começando com inserção de professor no início da lista para depois evoluir para duas listas (`professores` e `alunos`) ao testar a ordem de chegada entre professores, seguido de duplicidade para aluno e professor/outro tipo, e remoção em `cancelar` para usuário ausente, aluno e professor — além da refatoração que extraiu `estaNaFila(usuario)` reutilizando `posicao(usuario) > 0`.
- **O que tivemos de corrigir / validar:** Validamos que nenhuma regra da vez do próximo integrante (R4, R6 e validação de argumentos nulos/em branco) foi antecipada, garantindo que os futuros ciclos `[red]` continuem falhando como esperado. Conferimos cada commit individualmente, a cobertura de 100% de instruções e ramos em `FilaReservas` no JaCoCo, a assinatura GPG dos commits e que o PDF do enunciado não fosse commitado.

### 9. TDD de `FilaReservas` — R4, R6 e validações de argumentos (Vinicius Rodrigues)
- **O que pedimos à IA:** Completar a última etapa do revezamento de TDD na branch `tdd/fila-reservas` (R4: visitante não reserva; R6: limite máximo de 5 reservas; e validações de usuário nulo/em branco e tipo nulo lançando `IllegalArgumentException`), seguindo rigorosamente os ciclos `[red]` → `[green]` → `[refactor]`.
- **O que aproveitamos:** A quebra em 6 ciclos pequenos (`[red]` contendo apenas o teste novo e `[green]` com o código mínimo em `FilaReservas.java`), cobrindo R4, R6 (incluindo liberação de vaga após `proximo()`), `tipo` nulo em `reservar` e `usuario` nulo/vazio/espaços em `reservar`, `posicao` e `cancelar`, seguida do `[refactor]` extraindo `CAPACIDADE_MAXIMA` e `validarUsuario(usuario)`.
- **O que tivemos de corrigir / validar:** Conferimos a ordem das validações em `reservar` para garantir que entradas inválidas (`IllegalArgumentException`) sejam validadas antes das regras de estado (`IllegalStateException`), além de revisar cada commit individualmente no histórico da branch.
