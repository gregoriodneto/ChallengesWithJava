package org.greg.PedraPapelTesouraLagartoSpock;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner enter = new Scanner(System.in)) {
            StonePaperScissorsLizardSpock game =
                    new StonePaperScissorsLizardSpock(enter);

            game.player();
        }
    }
}
