package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilaReservasTest {

    @Test
    void filaNovaTemTamanhoZero() { // R1
        FilaReservas fila = new FilaReservas();
        assertEquals(0, fila.tamanho());
    }
}
