package org.greg.PedraPapelTesouraLagartoSpock.domain;

public class Round {
    private final Options player;
    private final Options computer;
    private final RoundResult result;
    private final String reason;

    public Round(Options player, Options computer, RoundResult result, String reason) {
        this.player = player;
        this.computer = computer;
        this.result = result;
        this.reason = reason;
    }

    public Options getPlayer() { return player; }
    public Options getComputer() { return computer; }
    public RoundResult getResult() { return result; }
    public String getReason() { return reason; }
}
