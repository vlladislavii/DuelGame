import java.util.HashMap;
import java.util.Map;

public class Simulation {
    private static final int DEFAULT_SIMULATIONS = 1000;

    private final int simulationCount;
    private final boolean perRoundAbility;

    public Simulation(boolean perRoundAbility) {
        this(DEFAULT_SIMULATIONS, perRoundAbility);
    }

    public Simulation(int simulationCount, boolean perRoundAbility) {
        this.simulationCount = simulationCount;
        this.perRoundAbility = perRoundAbility;
    }

    public void run() {
        System.out.println("Running " + simulationCount + " simulations...");
        System.out.println("Ability mode: " + (perRoundAbility ? "per-round" : "fixed"));
        System.out.println();

        // Track configurations (the combination of attack and defense values)
        Map<String, int[]> configurationWins = new HashMap<>();

        for (int i = 0; i < simulationCount; i++) {
            Character char1 = new Character("Character 1");
            Character char2 = new Character("Character 2");

            String config1 = getConfigKey(char1);
            String config2 = getConfigKey(char2);

            DuelGame game = new DuelGame(char1, char2, perRoundAbility, true);
            Character winner = game.run();

            // Track wins for each configuration
            updateWins(configurationWins, config1, winner == char1);
            updateWins(configurationWins, config2, winner == char2);
        }

        printResults(configurationWins);
    }

    private String getConfigKey(Character c) {
        return "atk=" + c.getAttackPower() + ",def=" + c.getDefensePower();
    }

    private void updateWins(Map<String, int[]> map, String config, boolean won) {
        map.computeIfAbsent(config, k -> new int[2]);
        int[] record = map.get(config);
        record[0]++; // total games
        if (won) {
            record[1]++; // wins
        }
    }

    private void printResults(Map<String, int[]> configurationWins) {
        System.out.println("=== Win Rates by Character Configuration ===");
        System.out.println();

        configurationWins.entrySet().stream()
                .sorted((a, b) -> {
                    double rateA = (double) a.getValue()[1] / a.getValue()[0];
                    double rateB = (double) b.getValue()[1] / b.getValue()[0];
                    return Double.compare(rateB, rateA);
                })
                .forEach(entry -> {
                    String config = entry.getKey();
                    int[] record = entry.getValue();
                    int total = record[0];
                    int wins = record[1];
                    double winRate = (double) wins / total * 100;
                    System.out.printf("%s: %.1f%% win rate (%d/%d games)%n",
                            config, winRate, wins, total);
                });
    }
}
