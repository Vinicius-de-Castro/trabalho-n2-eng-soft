package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private final List<String> professores = new ArrayList<>();
    private final List<String> alunos = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("Usuário obrigatório");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de usuário obrigatório");
        }
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("Visitante não pode reservar");
        }
        if (estaNaFila(usuario)) {
            throw new IllegalStateException("Usuário já está na fila");
        }
        if (tamanho() >= 5) {
            throw new IllegalStateException("Fila de reservas cheia");
        }
        if (tipo == TipoUsuario.PROFESSOR) {
            professores.add(usuario);
        } else {
            alunos.add(usuario);
        }
    }

    public int tamanho() {
        return professores.size() + alunos.size();
    }

    public int posicao(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("Usuário obrigatório");
        }
        int indiceProfessor = professores.indexOf(usuario);
        if (indiceProfessor >= 0) {
            return indiceProfessor + 1;
        }
        int indiceAluno = alunos.indexOf(usuario);
        if (indiceAluno >= 0) {
            return professores.size() + indiceAluno + 1;
        }
        return 0;
    }

    public boolean cancelar(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("Usuário obrigatório");
        }
        return professores.remove(usuario) || alunos.remove(usuario);
    }

    public Optional<String> proximo() {
        if (!professores.isEmpty()) {
            return Optional.of(professores.remove(0));
        }
        if (!alunos.isEmpty()) {
            return Optional.of(alunos.remove(0));
        }
        return Optional.empty();
    }

    private boolean estaNaFila(String usuario) {
        return posicao(usuario) > 0;
    }
}
