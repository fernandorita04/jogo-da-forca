package br.com.dio.forca.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import br.com.dio.forca.exception.JogoFinalizadoException;
import br.com.dio.forca.exception.LetraJaInformadaException;

public class JogoDaForca {

    private final static int COMPRIMENTO_INICIAL_LINHA_FORCA = 9;
    private final static int COMPRIMENTO_INICIAL_LINHA_FORCA_COM_SEPARADOR = 10;

    private final int tamanhoLinha;
    private final int tamanhoInicialForca;
    private final List<LetraDaForca> caminhoDaForca;
    private final List<LetraDaForca> caracteres;
    private final List<Character> tentativasFalhas = new ArrayList<>();

    private String forca;
    private StatusJogo statusJogo;

    public JogoDaForca(final List<LetraDaForca> caracteres) {
        var espacosEmBranco = " ".repeat(caracteres.size());
        var espacosComCaracter = "-".repeat(caracteres.size());
        this.tamanhoLinha = COMPRIMENTO_INICIAL_LINHA_FORCA_COM_SEPARADOR + espacosEmBranco.length();
        this.statusJogo = StatusJogo.PENDENTE;
        this.caminhoDaForca = construirPosicoesDoDesenhoDaForca();
        construirDesignForca(espacosEmBranco, espacosComCaracter);
        this.caracteres = setPosicaoCaracter(caracteres, espacosEmBranco.length());
        this.tamanhoInicialForca = forca.length();
    }


    public StatusJogo getStatusJogo() {
        return statusJogo;
    }

    public void inserirCaracter(final char caracter) {
        if (this.statusJogo != StatusJogo.PENDENTE) {
            var mensagem = this.statusJogo == StatusJogo.GANHOU ? "Parabéns, você ganhou!"
                    : "Você perdeu, tente novamente";
            throw new JogoFinalizadoException(mensagem);
        }

        List<LetraDaForca> found = this.caracteres.stream()
                .filter(c -> c.getLetra() == caracter)
                .toList();

        if (this.tentativasFalhas.contains(caracter)) {
            throw new LetraJaInformadaException("A letra " + caracter + " já foi informada anteriormente.");
        }

        if (found.isEmpty()) {
            tentativasFalhas.add(caracter);
            if (tentativasFalhas.size() >= 6) {
                this.statusJogo = StatusJogo.PERDEU;
            }
            reconstruirForca(this.caminhoDaForca.removeFirst());
            return;
        }

        if (found.getFirst().isVisivel()) {
            throw new LetraJaInformadaException("A letra " + caracter + " já foi informada anteriormente.");
        }

        this.caracteres.forEach(c -> {
            if (c.getLetra() == found.getFirst().getLetra()) {
                c.ativarVisibilidade();
            }
        });
        if (this.caracteres.stream().noneMatch(LetraDaForca::isInvisivel)) {
            this.statusJogo = statusJogo.GANHOU;
        }
        reconstruirForca(found.toArray(LetraDaForca[]::new));
    }

    @Override
    public String toString() {
        return forca;
    }

    private List<LetraDaForca> construirPosicoesDoDesenhoDaForca() {
        final var LINHA_CABECA = 3;
        final var LINHA_CORPO = 4;
        final var LINHA_PERNA = 5;
        return new ArrayList<>(
                List.of(
                        new LetraDaForca('0', this.tamanhoLinha * LINHA_CABECA + 9),
                        new LetraDaForca('|', this.tamanhoLinha * LINHA_CORPO + 10),
                        new LetraDaForca('/', this.tamanhoLinha * LINHA_CORPO + 9),
                        new LetraDaForca('\\', this.tamanhoLinha * LINHA_CORPO + 11),
                        new LetraDaForca('/', this.tamanhoLinha * LINHA_PERNA + 10),
                        new LetraDaForca('\\', this.tamanhoLinha * LINHA_PERNA + 12)));
    }

    private List<LetraDaForca> setPosicaoCaracter(final List<LetraDaForca> caracteres, final int qtEspacosEmBranco) {
        final var LETRA_LINHA = 6;
        for (int i = 0; i < caracteres.size(); i++) {
            caracteres.get(i).setPosicao(this.tamanhoLinha * LETRA_LINHA + COMPRIMENTO_INICIAL_LINHA_FORCA + i);
        }
        return caracteres;
    }

    private void reconstruirForca(final LetraDaForca... LetrasDaForca) {
        var construtorForca = new StringBuilder(this.forca);
        Stream.of(LetrasDaForca).forEach(h -> construtorForca.setCharAt(h.getPosicao(), h.getLetra()));
        var mensagemErro = this.tentativasFalhas.isEmpty() ? "" : "Tentativas" + this.tentativasFalhas;
        this.forca = construtorForca.substring(0, tamanhoInicialForca) + mensagemErro;
    }

    private void construirDesignForca(final String espacosEmBranco, final String espacosComCaracter) {
        this.forca = "  -----  " + espacosEmBranco + System.lineSeparator() +
                "  |   |  " + espacosEmBranco + System.lineSeparator() +
                "  |   |  " + espacosEmBranco + System.lineSeparator() +
                "  |      " + espacosEmBranco + System.lineSeparator() +
                "  |      " + espacosEmBranco + System.lineSeparator() +
                "  |      " + espacosEmBranco + System.lineSeparator() +
                "  |      " + espacosEmBranco + System.lineSeparator() +
                "  |      " + espacosEmBranco + System.lineSeparator() +
                "  |      " + espacosEmBranco + System.lineSeparator() +
                "=========" + espacosComCaracter + System.lineSeparator();

    }

}
