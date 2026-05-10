public class Main {
    public static void main(String[] args) {
        boolean perRoundAbility = false;
        boolean simulate = false;

        for (String arg : args) {
            if (arg.equals("--per-round") || arg.equals("-p")) {
                perRoundAbility = true;
            } else if (arg.equals("--fixed") || arg.equals("-f")) {
                perRoundAbility = false;
            } else if (arg.equals("--simulate") || arg.equals("-s")) {
                simulate = true;
            } else if (arg.equals("--help") || arg.equals("-h")) {
                printHelp();
                return;
            }
        }

        if (simulate) {
            Simulation simulation = new Simulation(perRoundAbility);
            simulation.run();
        } else {
            Character character1 = new Character("Character 1");
            Character character2 = new Character("Character 2");

            DuelGame game = new DuelGame(character1, character2, perRoundAbility);
            game.run();
        }
    }

    private static void printHelp() {
        System.out.println("Duel Game - Turn-based combat simulation");
        System.out.println();
        System.out.println("Usage: java Main [options]");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  --fixed, -f      Fixed ability (assigned once at start, default)");
        System.out.println("  --per-round, -p  Per-round ability (new random ability each round)");
        System.out.println("  --simulate, -s   Run 1000 simulations and print win rates");
        System.out.println("  --help, -h       Show this help message");
    }
}