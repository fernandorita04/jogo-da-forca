package br.com.dio.forca.model;

public class LetraDaForca {

    private final char letra;
    private boolean visivel;
    private int posicao;

    public LetraDaForca(char letra) {
        this.letra = letra;
        this.visivel = false;
    }

    public LetraDaForca(char letra, int posicao) {
        this.letra = letra;
        this.posicao = posicao;
        this.visivel = true;
    }

    public char getLetra() {
        return letra;
    }

    public boolean isVisivel() {
        return visivel;
    }

    public boolean isInvisivel() {
        return !visivel;
    }

    public void ativarVisibilidade() {
        this.visivel = true;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(final int posicao) {
        this.posicao = posicao;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + letra;
        result = prime * result + (visivel ? 1231 : 1237);
        result = prime * result + posicao;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        LetraDaForca other = (LetraDaForca) obj;
        if (letra != other.letra)
            return false;
        if (visivel != other.visivel)
            return false;
        if (posicao != other.posicao)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "LetraDaForca [letra=" + letra + ", visivel=" + visivel + ", posicao=" + posicao + "]";
    }


}
