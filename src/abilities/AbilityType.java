package abilities;

import java.util.Random;

public enum AbilityType {
    DAMAGE_REDUCTION("Damage Reduction"),
    POWER_STRIKE("Power Strike"),
    SECOND_WIND("Second Wind");

    private static final double ACTIVATION_CHANCE = 0.25;
    private static final Random random = new Random();

    private final String displayName;

    AbilityType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean tryActivate() {
        return random.nextDouble() < ACTIVATION_CHANCE;
    }

    public static AbilityType getRandomAbility() {
        AbilityType[] abilities = values();
        return abilities[random.nextInt(abilities.length)];
    }
}
