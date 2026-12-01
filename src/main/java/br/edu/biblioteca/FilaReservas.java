package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private final List<String> reservas = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        if (tipo == TipoUsuario.PROFESSOR) {
            reservas.add(0, usuario);
        } else {
            reservas.add(usuario);
        }
    }

    public int tamanho() {
        return reservas.size();
    }

    public int posicao(String usuario) {
        return reservas.indexOf(usuario) + 1; // indexOf devolve -1 se não achar, que vira 0
    }

    public Optional<String> proximo() {
        if (reservas.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(reservas.remove(0));
    }
}
