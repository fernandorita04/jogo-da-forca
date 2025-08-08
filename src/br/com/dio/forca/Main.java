package br.com.dio.forca;

import java.util.Scanner;
import java.util.stream.Stream;

import br.com.dio.forca.exception.JogoFinalizadoException;
import br.com.dio.forca.exception.LetraJaInformadaException;
import br.com.dio.forca.model.JogoDaForca;
import br.com.dio.forca.model.LetraDaForca;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        var caracter = Stream.of(args)
                .map(a -> a.toLowerCase().charAt(0))
                .map(LetraDaForca::new).toList();
        System.out.println(caracter);
        var jogoDaForca = new JogoDaForca(caracter);
        System.out.println("Bem vindo ao jogo da forca, tente adivinhar a palavra, boa sorte");
        System.out.println(jogoDaForca);
        var opcao = -1;
        while (opcao != 3) {
            System.out.println("Selecione uma das opções:");
            System.out.println("1. Informar uma letra");
            System.out.println("2. Verificar status do jogo");
            System.out.println("3. Sair");
            opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.printf("Informe uma letra: ");
                    var letra = scanner.next().charAt(0);
                    try {
                        jogoDaForca.inserirCaracter(letra);
                    } catch (LetraJaInformadaException ex) {
                        System.out.println(ex.getMessage());
                    } catch (JogoFinalizadoException ex) {
                        System.out.println(ex.getMessage());
                        System.exit(0);
                    }
                    System.out.println(jogoDaForca);
                    break;
                case 2:
                    System.out.println(jogoDaForca.getStatusJogo());
                    System.out.println(jogoDaForca);
                    break;
                case 3:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }
    }

}
