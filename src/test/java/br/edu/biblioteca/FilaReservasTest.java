package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;
import org.junit.jupiter.api.Test;

class FilaReservasTest {

    @Test
    void filaNovaTemTamanhoZero() { // R1
        FilaReservas fila = new FilaReservas();
        assertEquals(0, fila.tamanho());
    }

    @Test
    void filaNovaNaoTemProximo() { // R1
        FilaReservas fila = new FilaReservas();
        assertEquals(Optional.empty(), fila.proximo());
    }

    @Test
    void reservarAumentaOTamanho() { // R2
        FilaReservas fila = new FilaReservas();
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertEquals(1, fila.tamanho());
    }

    @Test
    void proximoRemoveAlunosNaOrdemDeChegada() { // R2
        FilaReservas fila = new FilaReservas();
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bia", TipoUsuario.ALUNO);
        assertEquals(Optional.of("ana"), fila.proximo());
        assertEquals(Optional.of("bia"), fila.proximo());
        assertEquals(0, fila.tamanho());
    }

    @Test
    void posicaoDeQuemNaoEstaNaFilaEZero() { // R8
        FilaReservas fila = new FilaReservas();
        assertEquals(0, fila.posicao("ana"));
    }

    @Test
    void posicaoComecaEm1NaOrdemDeChegada() { // R8
        FilaReservas fila = new FilaReservas();
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bia", TipoUsuario.ALUNO);
        assertEquals(1, fila.posicao("ana"));
        assertEquals(2, fila.posicao("bia"));
    }
}
