package org.greg.PedraPapelTesouraLagartoSpock.domain;

public enum Options {
    STONE,
    PAPER,
    SCISSORS,
    LIZARD,
    SPOCK;

    public boolean beats(Options other) {
        return switch (this) {
            case SCISSORS -> other == PAPER || other == LIZARD;
            case PAPER -> other == STONE || other == SPOCK;
            case STONE -> other == SCISSORS || other == LIZARD;
            case LIZARD -> other == SPOCK || other == PAPER;
            case SPOCK -> other == SCISSORS || other == STONE;
        };
    }

}
