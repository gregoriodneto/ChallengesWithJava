package org.greg.PedraPapelTesouraLagartoSpock.domain;

import java.util.Random;

public class GameEngine {
    private final Random random = new Random();

    public Round play(Options player) {
        Options computer = randomOption();
        RoundResult result = resolve(player, computer);
        String reason = reason(player, computer);

        return new Round(player, computer, result, reason);
    }

    private Options randomOption() {
        Options[] values = Options.values();
        return values[random.nextInt(values.length)];
    }

    private RoundResult resolve(Options player, Options computer) {
        if (player == computer) return RoundResult.DRAW;
        if (player.beats(computer)) return RoundResult.WIN;
        return RoundResult.LOSE;
    }

    private String reason(Options p1, Options p2) {
        if (p1 == p2) return "Ambos escolheram " + p1;
        if (p1.beats(p2)) return p1 + " vence " + p2;
        return p2 + " vence " + p1;
    }
}
