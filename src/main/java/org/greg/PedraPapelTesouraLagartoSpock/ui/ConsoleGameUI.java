package org.greg.PedraPapelTesouraLagartoSpock.ui;

import org.greg.PedraPapelTesouraLagartoSpock.domain.GameEngine;
import org.greg.PedraPapelTesouraLagartoSpock.domain.Options;
import org.greg.PedraPapelTesouraLagartoSpock.domain.Round;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleGameUI {
    private final Scanner scanner;
    private final GameEngine game;

    public ConsoleGameUI(Scanner scanner, GameEngine game) {
        this.scanner = scanner;
        this.game = game;
    }

    public void start() {
        System.out.print("Quantas rodadas? ");
        try {
            int rounds = scanner.nextInt();

            for (int i = 1; i <= rounds; i++) {
                System.out.println("Rodada " + i);
                menu();
                int option = scanner.nextInt();
                Options player = Options.values()[option - 1];
                Round round = game.play(player);
                printRound(round);
            }
        } catch (InputMismatchException e) {
            scanner.close();
            System.out.println("Você digitou um valor inválido.");
        }
    }

    private void printRound(Round round) {
        System.out.println("Você escolheu: " + round.getPlayer());
        System.out.println("Computador escolheu: " + round.getComputer());
        System.out.println("Resultado: " + round.getResult());
        System.out.println("Motivo: " + round.getReason());
        System.out.println();
    }

    private void menu() {
        System.out.println("1. Pedra");
        System.out.println("2. Papel");
        System.out.println("3. Tesoura");
        System.out.println("4. Lagarto");
        System.out.println("5. Spock");
    }
}
