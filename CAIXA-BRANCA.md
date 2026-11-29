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
