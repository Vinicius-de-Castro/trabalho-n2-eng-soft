# Projeto de Teste de Software — Biblioteca

Repositório da equipe para o trabalho de Engenharia de Software.

## Equipe
- **Vinicius Rodrigues**
- **Paulo Diego**
- **Claudemir Vieira**

## Prazos
- **24/11/2026 (23h59):** Entrega da **Fase 1** (Caixa-preta) — vale o último commit na `main`.
- **25/11/2026:** Arguição 1 (presencial e individual) + liberação do código-fonte.
- **30/11/2026 (23h59):** Entrega das **Fases 2 e 3** (Caixa-branca e TDD).
- **01 e 02/12/2026:** Arguição 2 (presencial e individual).

---

## Divisão da Fase 1 (Caixa-preta)

Cada integrante é responsável por levantar as classes de equivalência (válidas e inválidas) e os valores-limite dos seus métodos, escrever os testes JUnit 5 no seu arquivo, preencher a sua seção em `PLANO-DE-TESTES.md` e registrar todas as falhas encontradas em `DEFEITOS.md`.

| Integrante | Métodos | Arquivo de teste |
| :--- | :--- | :--- |
| **Vinicius Rodrigues** | `prazoDias`, `limiteEmprestimos`, `dataDevolucao` | `src/test/java/br/edu/biblioteca/PrazoLimiteDevolucaoTest.java` |
| **Paulo Diego** | `multaCentavos`, `multaTotalCentavos` | `src/test/java/br/edu/biblioteca/MultasTest.java` |
| **Claudemir Vieira** | `podeEmprestar`, `podeRenovar` | `src/test/java/br/edu/biblioteca/EmprestimoERenovacaoTest.java` |

---

## Como rodar os testes
Requisitos: **JDK 17+** e Maven (ou abrir a pasta `kit-fase1` diretamente no IntelliJ / VS Code / Eclipse).

```bash
mvn test
```

Os relatórios ficam em `target/surefire-reports/`. O `pom.xml` está configurado com `<testFailureIgnore>true</testFailureIgnore>`, então o build não falha quando um teste encontra um defeito.

---

## Fluxo de Git combinado

| Fase | Modelo | Branches |
| :--- | :--- | :--- |
| 1 e 2 | Uma branch por integrante, criada a partir da `main` e integrada por Pull Request | Fase 1: `test/<nome>-...`. Fase 2: `test/<nome>-caixa-branca` |
| 3 | Uma branch só, compartilhada em revezamento | `tdd/fila-reservas` |

Na fase 3 cada um faz `git pull` em `tdd/fila-reservas`, faz os seus ciclos `[red]`/`[green]`/`[refactor]`, faz `git push` e avisa o próximo. O merge na `main` é feito uma vez, no final, com **"Create a merge commit"**, nunca com "Squash and merge", para não perder o histórico de TDD.

### Fase 1
1. Crie uma branch a partir da `main` para a sua parte:
   ```bash
   git checkout -b test/vinicius-prazo-devolucao
   git checkout -b test/paulo-multas
   git checkout -b test/claudemir-emprestimo-renovacao
   ```
2. Faça commits claros conforme avança.
3. Abra Pull Request (ou faça merge) na `main` até **23/11** para revisarmos juntos antes do prazo final (**24/11 às 23h59**).

---

## Regras importantes (não quebrar!)
- **Não descompilar `lib/biblioteca-1.0.jar`** na Fase 1.
- **O resultado esperado vem sempre da especificação (Anexo A).** Nunca altere o `assert` para bater com o retorno do sistema — teste falhando significa defeito encontrado.
- **Não alterar nomes de classes ou métodos do Anexo A.**
- **Registrar uso de IA** em `USO-DE-IA.md` (o que pediu, o que aproveitou e o que corrigiu).
- **Preparação para a Arguição 1 (25/11):** 60% da nota é individual e o professor sorteia quem responde sobre qualquer método. Antes da aula, faremos uma revisão rápida onde cada um explica seus testes aos colegas.

---

## Divisão das Fases 2 e 3 (prazo: 30/11, 23h59)

Cada um continua dono dos métodos que testou na fase 1.

### Passo 0 — Integração do código-fonte
Ninguém começa antes deste commit estar na `main`.
1. Seguir o `LEIAME.md` da `atualizacao-fase2`: apagar `lib/`, trocar o `pom.xml`, copiar `src/main/java`. **Não corrigir `RegrasBiblioteca`.**
2. Rodar `mvn test` **só com a suíte da fase 1** e anotar a cobertura de instruções e de ramos de `RegrasBiblioteca` ("antes") em `CAIXA-BRANCA.md`. Esse número tem que ser medido antes de alguém acrescentar testes.
3. Criar o esqueleto de `CAIXA-BRANCA.md` com uma seção por integrante e commitar.

### Fase 2 — Caixa-branca

| Integrante | Grafo + V(G) + conjunto-base | Completar 100% de ramos (JaCoCo) em | Arquivo de teste |
| :--- | :--- | :--- | :--- |
| **Paulo Diego** | `multaCentavos` | `multaCentavos`, `multaTotalCentavos` | `MultasTest.java` |
| **Claudemir Vieira** | `podeRenovar` | `podeEmprestar`, `podeRenovar` | `EmprestimoERenovacaoTest.java` |
| **Vinicius Rodrigues** | `multaTotalCentavos` | `prazoDias`, `limiteEmprestimos`, `dataDevolucao` | `PrazoLimiteDevolucaoTest.java` |

Para o seu método, cada um entrega na sua seção de `CAIXA-BRANCA.md`:
- o grafo de fluxo de controle (foto de desenho à mão vale, salvar em `docs/`);
- V(G) pelas **três fórmulas**: `E − N + 2`, `nós predicado + 1` e `nº de regiões`. Convenção da aula: `if`, `for`, `while`, `case` e ternário contam; `&&`/`||` e chamadas de método **não** contam;
- os caminhos do conjunto-base e o nome do teste que cobre cada caminho. O valor esperado continua vindo **da especificação**, nunca do código.

Para a cobertura: o JaCoCo conta cada lado de `&&`/`||` como ramo, então 100% de ramos pode exigir mais casos que o conjunto-base. Ramo que não der para cobrir precisa de justificativa escrita em `CAIXA-BRANCA.md`.

Cada um também atualiza `DEFEITOS.md` com os defeitos dos seus métodos que **só apareceram agora**, com `Fase 2` na coluna Fase.

**Fechamento:** depois do merge de todo mundo, rodar `mvn test` de novo e anotar a cobertura "depois" em `CAIXA-BRANCA.md`.

### Fase 3 — TDD (`FilaReservas`) em revezamento

Em revezamento, numa branch só, `tdd/fila-reservas`: cada um puxa a branch, faz os ciclos dele e passa a vez.

| Ordem | Integrante | Regras |
| :--- | :--- | :--- |
| 1º | **Paulo Diego** | R1 (fila nova vazia), R2 (ordem de chegada entre alunos), R8 (`posicao`) |
| 2º | **Claudemir Vieira** | R3 (professor à frente dos alunos), R5 (usuário repetido), R7 (`cancelar`) |
| 3º | **Vinicius Rodrigues** | R4 (visitante não reserva), R6 (máximo de 5), argumentos inválidos (usuário nulo ou em branco, tipo nulo) |

Regras do ciclo, que **valem para todos**:
- Um teste por vez. Commit `[red] <descrição>` contendo **só o teste novo**, falhando (ou sem compilar). Depois `[green] <descrição>` com o **mínimo** de código para passar. `[refactor] <descrição>` quando houver algo a limpar, sem mudar o comportamento.
- Antes de passar a vez: `mvn test` verde (exceto os testes de `RegrasBiblioteca` que já falham por defeito), `git push` e um aviso no grupo.
- Ao final, o merge de `tdd/fila-reservas` na `main` é feito

### Todos
- Registrar o próprio uso de IA em `USO-DE-IA.md`, numa nova seção `Fase 2 e 3`.
- **30/11 à noite:** revisão juntos antes do prazo. Cada um explica aos outros o seu grafo e os seus ciclos de TDD. É o treino para a arguição 2.
