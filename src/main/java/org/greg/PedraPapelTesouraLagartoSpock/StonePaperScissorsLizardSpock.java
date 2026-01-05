package org.greg.PedraPapelTesouraLagartoSpock;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class StonePaperScissorsLizardSpock {
    private Scanner enter;
    private int pointsPlayer;
    private int pointsComputer;

    StonePaperScissorsLizardSpock(Scanner enter) {
        this.enter = enter;
        this.pointsPlayer = 0;
        this.pointsComputer = 0;
    }


    public void player() {
        System.out.println("Bem vindo ao jogo Pedra, Papel, Tesoura, Lagarto e Spock!\n");

        System.out.print("Quantas rodadas você quer jogar? ");
        int qtdRounds = enter.nextInt();
        int i = 1;
        while(i <= qtdRounds) {
            System.out.println("===== Rodada " + i + " de " + qtdRounds + "=====");
            menu();
            int option = enter.nextInt();
            boolean containsInMenu = optionsMenu().contains(option);
            if (!containsInMenu) {
                System.out.println("O valor tem que ser igual o do Menu. Tentar novamente.");
                continue;
            }
            stateMachine(option);
            System.out.println();
            i++;
        }
    }

    private void stateMachine(int option) {
        int computerOption = computerChoiceOption();
        Options choiceComputer = stateMachineOption(computerOption);
        Options choicePlayer = stateMachineOption(option);

        if (choicePlayer != null) {
            RoundResult playerOneWin = resolve(choicePlayer, choiceComputer);
            String result = resultChoiceEnterPlayers(choicePlayer, choiceComputer, playerOneWin);
            System.out.println(result);
            return;
        }
    }

    private String resultChoiceEnterPlayers(Options p1, Options p2, RoundResult playerOneWin) {
        String flag = playerOneWin == RoundResult.WIN ? "venceu" : playerOneWin == RoundResult.LOSE ? "perdeu" : "empatou";
        String txt = "Você " + flag +" esta rodada por que ";
        if (p1.equals(Options.SCISSORS) && p2.equals(Options.PAPER)) {
            txt += "Tesoura corta Papel";
        } else if (p1.equals(Options.PAPER) && p2.equals(Options.STONE)) {
            txt += "Papel cobre Pedra";
        } else if (p1.equals(Options.STONE) && p2.equals(Options.LIZARD)) {
            txt += "Papel cobre Pedra";
        } else if (p1.equals(Options.LIZARD) && p2.equals(Options.SPOCK)) {
            txt += "Lagarto envenena Spock";
        } else if (p1.equals(Options.SPOCK) && p2.equals(Options.SCISSORS)) {
            txt += "Spock esmaga Tesoura";
        } else if (p1.equals(Options.SCISSORS) && p2.equals(Options.LIZARD)) {
            txt += "Tesoura decapita Lagarto";
        } else if (p1.equals(Options.LIZARD) && p2.equals(Options.PAPER)) {
            txt += "Lagarto come Papel";
        } else if (p1.equals(Options.PAPER) && p2.equals(Options.SPOCK)) {
            txt += "Papel refuta Spock";
        } else if (p1.equals(Options.SPOCK) && p2.equals(Options.STONE)) {
            txt += "Spock vaporiza Pedra";
        } else if (p1.equals(Options.STONE) && p2.equals(Options.SCISSORS)) {
            txt += "Pedra amassa Tesoura";
        }
        return txt;
    }

    private RoundResult resolve(Options player, Options computer) {
        if (player == computer) return RoundResult.DRAW;
        if (player.beats(computer)) return RoundResult.WIN;
        return RoundResult.LOSE;
    }

    private Options stateMachineOption(int option) {
        return switch (option) {
            case 1 -> Options.STONE;
            case 2 -> Options.PAPER;
            case 3 -> Options.SCISSORS;
            case 4 -> Options.LIZARD;
            case 5 -> Options.SPOCK;
            default -> null;
        };
    }

    private List<Integer> optionsMenu() {
        Integer[] options = new Integer[]{1, 2, 3, 4, 5};
        return Arrays.asList(options);
    }

    private int computerChoiceOption() {
        Random r = new Random();
        int min = 1, max = 5;
        return r.nextInt(max - min + 1) + min;
    }

    private void menu() {
        System.out.println("Escolha sua opção:");
        System.out.println("1. Pedra");
        System.out.println("2. Papel");
        System.out.println("3. Tesoura");
        System.out.println("4. Lagarto");
        System.out.println("5. Spock");
        System.out.print("Digite (1 a 5): ");
    }
}
