# Caixa-Branca — `RegrasBiblioteca`

## 1. Cobertura (JaCoCo)

Medida com `mvn clean test` (JaCoCo 0.8.12, JDK 21). Relatório em `target/site/jacoco/index.html`.

### Antes: só a suíte da fase 1 (210 testes)

| Método | Instruções | Ramos |
| :--- | :---: | :---: |
| `prazoDias` | 14/14 | 3/3 |
| `dataDevolucao` | 24/24 | 4/4 |
| `limiteEmprestimos` | 14/14 | 3/3 |
| `multaCentavos` | 32/32 | 4/4 |
| `podeEmprestar` | 24/24 | 8/8 |
| `podeRenovar` | 28/28 | 10/10 |
| `multaTotalCentavos` | 36/36 | 6/6 |
| `exigirTipo` | 8/8 | 2/2 |
| **`RegrasBiblioteca` (total)** | **183/183 (100%)** | **40/40 (100%)** |

A suíte da fase 1 já exercita todos os ramos. Os testes novos da fase 2 saem dos caminhos do conjunto-base.

### Depois: fase 1 + testes da fase 2

| Métrica | Antes | Depois |
| :--- | :---: | :---: |
| Instruções | 183/183 (100%) | 183/183 (100%) |
| Ramos | 40/40 (100%) | 40/40 (100%) |

---

## 2. `multaCentavos` (Paulo Diego)

```java
52  public int multaCentavos(TipoUsuario tipo, int diasAtraso) {
53      exigirTipo(tipo);                              // nó 1
54      int dias = diasAtraso;                         // nó 1
55      if (tipo == TipoUsuario.PROFESSOR) {           // nó 2 (predicado)
56          dias = Math.max(0, diasAtraso - 2);        // nó 3
57      }
58      int multa;
59      if (dias <= 11) {                              // nó 4 (predicado)
60          multa = dias * 100;                        // nó 5
61      } else {
62          multa = 1000 + (dias - 10) * 200;          // nó 6
63      }
64      return multa;                                  // nó 7
65  }
```

### Grafo de fluxo de controle

![Grafo de fluxo de controle de multaCentavos](docs/grafo-multaCentavos.png)

| Nó | Código |
| :---: | :--- |
| 1 | `exigirTipo(tipo); int dias = diasAtraso;` |
| 2 | `if (tipo == PROFESSOR)` (predicado) |
| 3 | `dias = Math.max(0, diasAtraso - 2);` |
| 4 | `if (dias <= 11)` (predicado) |
| 5 | `multa = dias * 100;` |
| 6 | `multa = 1000 + (dias - 10) * 200;` |
| 7 | `return multa;` |

Arestas: 1->2, 2->3, 2->4, 3->4, 4->5, 4->6, 5->7, 6->7.

OBS: grafo feito no https://csacademy.com/app/graph_editor/

### V(G)

| Fórmula | Cálculo | V(G) |
| :--- | :--- | :---: |
| `E − N + 2` | 8 − 7 + 2 | 3 |
| Nós predicado + 1 | 2 (nós 2 e 4) + 1 | 3 |
| Nº de regiões | 2 internas (2-3-4 e 4-5-7-6) + 1 externa | 3 |

### Conjunto-base de caminhos

| Caminho | Nós percorridos | Entrada | Esperado (especificação) | Obtido | Teste |
| :--- | :--- | :--- | :--- | :--- | :--- |
| C1 | 1-2-4-5-7 | `ALUNO, 5` | `500` | `500` | `MultaCentavosCaminhosBaseTest.caminho1AlunoNaFaixaDeUmReal` |
| C2 | 1-2-3-4-5-7 | `PROFESSOR, 8` | `500` (5 dias cobrados) | `600` ❌ | `MultaCentavosCaminhosBaseTest.caminho2ProfessorNaFaixaDeUmReal` |
| C3 | 1-2-4-6-7 | `ALUNO, 20` | `3000` | `3000` | `MultaCentavosCaminhosBaseTest.caminho3AlunoNaFaixaDeDoisReais` |

C2 falha porque a carência no código é de 2 dias (linha 56), não de 3. Esse defeito já tinha sido encontrado na fase 1.

### Cobertura de `multaCentavos` e `multaTotalCentavos`

Os dois métodos já estavam em 100% de ramos com a suíte da fase 1 (4/4 e 6/6), então não foi preciso nenhum teste extra para a cobertura. Os testes de caminho acima só documentam o conjunto-base.

---

## 3. `podeRenovar` (Claudemir Vieira)

```java
78  public boolean podeRenovar(TipoUsuario tipo, int renovacoesFeitas,
79                             boolean possuiReserva, boolean emAtraso) {
80      exigirTipo(tipo);                                                // nó 1
81      if (renovacoesFeitas < 0) {                                      // nó 2 (predicado)
82          throw new IllegalArgumentException("renovações negativas");  // nó 3
83      }
84      int maximo = (tipo == TipoUsuario.PROFESSOR) ? 4 : 2;            // nó 4 (predicado), nós 5 e 6
85      return renovacoesFeitas < maximo && !possuiReserva && !emAtraso; // nó 7
86  }                                                                    // nó 8 (fim)
```

### Grafo de fluxo de controle

![Grafo de fluxo de controle de podeRenovar](docs/grafo-podeRenovar.png)

| Nó | Código |
| :---: | :--- |
| 1 | `exigirTipo(tipo);` |
| 2 | `if (renovacoesFeitas < 0)` (predicado) |
| 3 | `throw new IllegalArgumentException("renovações negativas");` |
| 4 | `(tipo == TipoUsuario.PROFESSOR) ?` (predicado) |
| 5 | `maximo = 4` |
| 6 | `maximo = 2` |
| 7 | `return renovacoesFeitas < maximo && !possuiReserva && !emAtraso;` |
| 8 | `fim` (saída única do método) |

Arestas: 1->2, 2->3, 2->4, 3->8, 4->5, 4->6, 5->7, 6->7, 7->8.

> **Observação sobre convenções:** conforme o enunciado, chamadas a outros métodos (`exigirTipo`) e operadores lógicos `&&` na linha 85 não contam como nós predicado, enquanto o `if` (nó 2) e o operador ternário `? :` (nó 4) contam. Como o método possui duas saídas distintas (`throw` no nó 3 e `return` no nó 7), ambas convergem para o nó de saída única `8` (`fim`), preservando o grafo de entrada única e saída única exigido pelas três fórmulas de McCabe.

### V(G)

| Fórmula | Cálculo | V(G) |
| :--- | :--- | :---: |
| `E − N + 2` | 9 − 8 + 2 | 3 |
| Nós predicado + 1 | 2 (nós 2 e 4) + 1 | 3 |
| Nº de regiões | 2 internas (2-3-8-7-5-4 e 4-5-7-6) + 1 externa | 3 |

### Conjunto-base de caminhos

| Caminho | Nós percorridos | Entrada | Esperado (especificação) | Obtido | Teste |
| :--- | :--- | :--- | :--- | :--- | :--- |
| C1 | 1-2-3-8 | `ALUNO, -1, false, false` | `IllegalArgumentException` | `IllegalArgumentException` | `PodeRenovarCaminhosBaseTest.caminho1RenovacoesNegativas` |
| C2 | 1-2-4-5-7-8 | `PROFESSOR, 2, false, false` | `true` | `true` | `PodeRenovarCaminhosBaseTest.caminho2ProfessorDentroDoLimite` |
| C3 | 1-2-4-6-7-8 | `ALUNO, 1, false, false` | `true` | `true` | `PodeRenovarCaminhosBaseTest.caminho3AlunoDentroDoLimite` |

Os três caminhos do conjunto-base cobrem todas as 9 arestas do grafo e passam na implementação atual. Os dois defeitos existentes na linha 84 (`maximo = 4` para `PROFESSOR` em vez de `3`, e ausência de bloqueio para `VISITANTE`, que cai no ramo `: 2`) já eram revelados pelos testes de fronteira e partição da fase 1 (`PROFESSOR, 3, false, false` e `VISITANTE, 0/1, false, false`), ilustrando que percorrer o conjunto-base sozinho não garante detectar defeitos de valor ou requisito omitido sem entradas adequadas.

### Cobertura de `podeRenovar`

O método já estava em 100% de instruções (28/28) e 100% de ramos (10/10) no JaCoCo com a suíte da fase 1 — incluindo os 6 ramos de curto-circuito dos operadores `&&` na linha 85 (`renovacoesFeitas < maximo`, `!possuiReserva`, `!emAtraso`), além dos 2 ramos do `if` (linha 81) e dos 2 ramos do ternário (linha 84). Não foi necessário adicionar testes extras para cobertura de ramos; os 3 testes acima formalizam o conjunto-base de caminhos.

---

## 4. `multaTotalCentavos` (Vinicius Rodrigues)

```java
88  public int multaTotalCentavos(TipoUsuario tipo, int[] diasAtrasoPorEmprestimo) {
89      exigirTipo(tipo);                                                       // nó 1
90      if (diasAtrasoPorEmprestimo == null) {                                  // nó 2 (predicado)
91          throw new IllegalArgumentException("lista de atrasos obrigatória"); // nó 3
92      }
93      int total = 0;                                                          // nó 4
94      for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++) {              // nó 5 (predicado)
95          total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);           // nó 6
96      }
97      if (total > TETO_MULTA_TOTAL_CENTAVOS) {                                // nó 7 (predicado)
98          total = TETO_MULTA_TOTAL_CENTAVOS;                                  // nó 8
99      }
100     return total;                                                           // nó 9
101 }                                                                           // nó 10 (fim)
```

### Grafo de fluxo de controle

![Grafo de fluxo de controle de multaTotalCentavos](docs/grafo-multaTotalCentavos.png)

| Nó | Código |
| :---: | :--- |
| 1 | `exigirTipo(tipo);` |
| 2 | `if (diasAtrasoPorEmprestimo == null)` (predicado) |
| 3 | `throw new IllegalArgumentException("lista de atrasos obrigatória");` |
| 4 | `int total = 0; int i = 1;` |
| 5 | `for (...; i < diasAtrasoPorEmprestimo.length; ...)` (predicado) |
| 6 | `total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]); i++;` |
| 7 | `if (total > TETO_MULTA_TOTAL_CENTAVOS)` (predicado) |
| 8 | `total = TETO_MULTA_TOTAL_CENTAVOS;` |
| 9 | `return total;` |
| 10 | `fim` (saída única do método) |

Arestas: `1->2`, `2->3`, `2->4`, `3->10`, `4->5`, `5->6`, `6->5`, `5->7`, `7->8`, `7->9`, `8->9`, `9->10`.

> **Observação sobre convenções:** chamadas a outros métodos (`exigirTipo` e `multaCentavos`) não contam como nós predicado. Apenas o `if` da linha 90 (nó 2), o `for` da linha 94 (nó 5) e o `if` da linha 97 (nó 7) são predicados. Assim como em `podeRenovar`, as duas saídas (`throw` no nó 3 e `return` no nó 9) convergem para o nó de saída única `10` (`fim`), mantendo o grafo planar de entrada e saída únicas exigido pelas três fórmulas de McCabe.

### V(G)

| Fórmula | Cálculo | V(G) |
| :--- | :--- | :---: |
| `E − N + 2` | `12 − 10 + 2` | `4` |
| Nós predicado + 1 | `3 (nós 2, 5 e 7) + 1` | `4` |
| Nº de regiões | `3 internas (R1, R2, R3) + 1 externa (R4)` | `4` |

### Conjunto-base de caminhos

| Caminho | Nós percorridos | Entrada | Esperado (especificação) | Obtido | Teste |
| :--- | :--- | :--- | :--- | :--- | :--- |
| C1 | `1-2-3-10` | `ALUNO, null` | `IllegalArgumentException` | `IllegalArgumentException` | `MultaTotalCentavosCaminhosBaseTest.caminho1ListaNula` |
| C2 | `1-2-4-5-7-9-10` | `ALUNO, {}` | `0` | `0` | `MultaTotalCentavosCaminhosBaseTest.caminho2ListaVazia` |
| C3 | `1-2-4-5-6-5-7-9-10` | `ALUNO, {0, 5}` | `500` | `500` | `MultaTotalCentavosCaminhosBaseTest.caminho3EntraNoLacoSemTeto` |
| C4 | `1-2-4-5-6-5-...-7-8-9-10` | `ALUNO, {0, 30, 30, 30}` | `10000` | `10000` | `MultaTotalCentavosCaminhosBaseTest.caminho4EntraNoLacoEAtingeTeto` |

Os 4 caminhos cobrem todas as 12 arestas do grafo. Nota-se que, embora os 4 testes do conjunto-base passem com essas entradas, o defeito da linha 94 (`i = 1` ignorando o primeiro elemento) e a falta de validação de elementos negativos continuam presentes no código — já revelados pelos testes da fase 1 (`{12}`, `{5, 12}`, `{-1, 5}`).

### Cobertura de `prazoDias`, `limiteEmprestimos` e `dataDevolucao`

Os três métodos já atingiam 100% de instruções e 100% de ramos no JaCoCo com a suíte da fase 1 (`prazoDias`: 14/14 e 3/3; `limiteEmprestimos`: 14/14 e 3/3; `dataDevolucao`: 24/24 e 4/4). Ainda assim, ao inspecionar a linha 34 de `dataDevolucao` na fase 2, identificamos um defeito novo não isolado na fase 1 (`retirada.getDayOfWeek() == SUNDAY` em vez de `devolucao.getDayOfWeek() == SUNDAY`), e adicionamos o teste `professorRetirandoNoDomingoNaoAdiaDevolucaoEmDiaUtil` em `PrazoLimiteDevolucaoTest.java` (registrado em `DEFEITOS.md`).

---

## 5. Ramos não cobertos

Nenhum: a cobertura de instruções (183/183) e de ramos (40/40) de `RegrasBiblioteca` é de **100%**.
