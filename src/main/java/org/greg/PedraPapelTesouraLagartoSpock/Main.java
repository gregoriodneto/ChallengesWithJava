package org.greg.PedraPapelTesouraLagartoSpock;

import org.greg.PedraPapelTesouraLagartoSpock.domain.GameEngine;
import org.greg.PedraPapelTesouraLagartoSpock.ui.ConsoleGameUI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameEngine game = new GameEngine();
        ConsoleGameUI ui = new ConsoleGameUI(scanner, game);
        ui.start();
    }
}
