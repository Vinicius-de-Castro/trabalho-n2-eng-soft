package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import org.junit.jupiter.api.Test;

class FilaReservasTest {

    private final FilaReservas fila = new FilaReservas();

    @Test
    void filaNovaTemTamanhoZero() { // R1
        assertEquals(0, fila.tamanho());
    }

    @Test
    void filaNovaNaoTemProximo() { // R1
        assertEquals(Optional.empty(), fila.proximo());
    }

    @Test
    void reservarAumentaOTamanho() { // R2
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertEquals(1, fila.tamanho());
    }

    @Test
    void proximoRemoveAlunosNaOrdemDeChegada() { // R2
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bia", TipoUsuario.ALUNO);
        assertEquals(Optional.of("ana"), fila.proximo());
        assertEquals(Optional.of("bia"), fila.proximo());
        assertEquals(0, fila.tamanho());
    }

    @Test
    void posicaoDeQuemNaoEstaNaFilaEZero() { // R8
        assertEquals(0, fila.posicao("ana"));
    }

    @Test
    void posicaoComecaEm1NaOrdemDeChegada() { // R8
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bia", TipoUsuario.ALUNO);
        assertEquals(1, fila.posicao("ana"));
        assertEquals(2, fila.posicao("bia"));
    }

    @Test
    void professorFicaAFrenteDeAlunoNaFila() { // R3
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("carlos", TipoUsuario.PROFESSOR);
        assertEquals(1, fila.posicao("carlos"));
        assertEquals(2, fila.posicao("ana"));
        assertEquals(Optional.of("carlos"), fila.proximo());
        assertEquals(Optional.of("ana"), fila.proximo());
    }

    @Test
    void entreProfessoresValeAOrdemDeChegada() { // R3
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("carlos", TipoUsuario.PROFESSOR);
        fila.reservar("bia", TipoUsuario.ALUNO);
        fila.reservar("diana", TipoUsuario.PROFESSOR);
        assertEquals(1, fila.posicao("carlos"));
        assertEquals(2, fila.posicao("diana"));
        assertEquals(3, fila.posicao("ana"));
        assertEquals(4, fila.posicao("bia"));
        assertEquals(Optional.of("carlos"), fila.proximo());
        assertEquals(Optional.of("diana"), fila.proximo());
        assertEquals(Optional.of("ana"), fila.proximo());
        assertEquals(Optional.of("bia"), fila.proximo());
    }

    @Test
    void alunoRepetidoNaFilaLancaExcecao() { // R5
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertThrows(IllegalStateException.class, () -> fila.reservar("ana", TipoUsuario.ALUNO));
        assertEquals(1, fila.tamanho());
    }

    @Test
    void professorRepetidoOuOutroTipoLancaExcecao() { // R5
        fila.reservar("carlos", TipoUsuario.PROFESSOR);
        assertThrows(IllegalStateException.class, () -> fila.reservar("carlos", TipoUsuario.PROFESSOR));
        assertThrows(IllegalStateException.class, () -> fila.reservar("carlos", TipoUsuario.ALUNO));
        assertEquals(1, fila.tamanho());
    }

    @Test
    void cancelarUsuarioForaDaFilaDevolveFalse() { // R7
        assertFalse(fila.cancelar("ana"));
    }

    @Test
    void cancelarAlunoRemoveDaFilaEDevolveTrue() { // R7
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bia", TipoUsuario.ALUNO);
        assertTrue(fila.cancelar("ana"));
        assertFalse(fila.cancelar("ana"));
        assertEquals(1, fila.tamanho());
        assertEquals(0, fila.posicao("ana"));
        assertEquals(1, fila.posicao("bia"));
    }

    @Test
    void cancelarProfessorRemoveDaFilaEDevolveTrue() { // R7
        fila.reservar("carlos", TipoUsuario.PROFESSOR);
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertTrue(fila.cancelar("carlos"));
        assertEquals(1, fila.tamanho());
        assertEquals(0, fila.posicao("carlos"));
        assertEquals(1, fila.posicao("ana"));
        assertEquals(Optional.of("ana"), fila.proximo());
    }

    @Test
    void visitanteNaoPodeReservar() { // R4
        assertThrows(IllegalStateException.class, () -> fila.reservar("lucas", TipoUsuario.VISITANTE));
        assertEquals(0, fila.tamanho());
    }

    @Test
    void filaComportaNoMaximoCincoReservas() { // R6
        fila.reservar("u1", TipoUsuario.ALUNO);
        fila.reservar("u2", TipoUsuario.ALUNO);
        fila.reservar("u3", TipoUsuario.PROFESSOR);
        fila.reservar("u4", TipoUsuario.ALUNO);
        fila.reservar("u5", TipoUsuario.PROFESSOR);
        assertEquals(5, fila.tamanho());

        assertThrows(IllegalStateException.class, () -> fila.reservar("u6", TipoUsuario.ALUNO));
        assertThrows(IllegalStateException.class, () -> fila.reservar("u7", TipoUsuario.PROFESSOR));
        assertEquals(5, fila.tamanho());

        fila.proximo();
        fila.reservar("u6", TipoUsuario.ALUNO);
        assertEquals(5, fila.tamanho());
    }

    @Test
    void reservarComTipoNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("ana", null));
        assertEquals(0, fila.tamanho());
    }

    @Test
    void reservarComUsuarioNuloOuEmBrancoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> fila.reservar(null, TipoUsuario.ALUNO));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("", TipoUsuario.ALUNO));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("   ", TipoUsuario.PROFESSOR));
        assertEquals(0, fila.tamanho());
    }

    @Test
    void posicaoComUsuarioNuloOuEmBrancoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> fila.posicao(null));
        assertThrows(IllegalArgumentException.class, () -> fila.posicao(""));
        assertThrows(IllegalArgumentException.class, () -> fila.posicao("   "));
    }

    @Test
    void cancelarComUsuarioNuloOuEmBrancoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar(null));
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar(""));
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar("   "));
    }
}
