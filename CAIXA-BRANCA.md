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
| Instruções | 183/183 (100%) | _a medir_ |
| Ramos | 40/40 (100%) | _a medir_ |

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

### Grafo de fluxo de controle

_(imagem em `docs/`)_

### V(G)

| Fórmula | Cálculo | V(G) |
| :--- | :--- | :---: |
| `E − N + 2` | | |
| Nós predicado + 1 | | |
| Nº de regiões | | |

### Conjunto-base de caminhos

| Caminho | Nós percorridos | Entrada | Esperado (especificação) | Teste |
| :--- | :--- | :--- | :--- | :--- |
| | | | | |

---

## 4. `multaTotalCentavos` (Vinicius Rodrigues)

### Grafo de fluxo de controle

_(imagem em `docs/`)_

### V(G)

| Fórmula | Cálculo | V(G) |
| :--- | :--- | :---: |
| `E − N + 2` | | |
| Nós predicado + 1 | | |
| Nº de regiões | | |

### Conjunto-base de caminhos

| Caminho | Nós percorridos | Entrada | Esperado (especificação) | Teste |
| :--- | :--- | :--- | :--- | :--- |
| | | | | |

---

## 5. Ramos não cobertos

Nenhum até agora: a cobertura de ramos já é de 100% com a suíte da fase 1.
