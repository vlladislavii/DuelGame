import abilities.AbilityType;

import java.util.Random;

public class DuelGame {
    private static final double POWER_STRIKE_MULTIPLIER = 1.5;
    private static final double DAMAGE_REDUCTION_MULTIPLIER = 0.5;
    private static final int SECOND_WIND_THRESHOLD = 30;
    private static final int SECOND_WIND_HEAL = 5;

    private final Character character1;
    private final Character character2;
    private final boolean perRoundAbility;
    private final boolean silent;
    private final Random random;

    public DuelGame(Character character1, Character character2, boolean perRoundAbility) {
        this(character1, character2, perRoundAbility, false);
    }

    public DuelGame(Character character1, Character character2, boolean perRoundAbility, boolean silent) {
        this.character1 = character1;
        this.character2 = character2;
        this.perRoundAbility = perRoundAbility;
        this.silent = silent;
        this.random = new Random();
    }

    public Character run() {
        print(character1.toString());
        print(character2.toString());

        // Randomly decide who attacks first
        boolean character1AttacksFirst = random.nextBoolean();
        Character attacker = character1AttacksFirst ? character1 : character2;
        Character defender = character1AttacksFirst ? character2 : character1;

        int round = 1;
        while (character1.isAlive() && character2.isAlive()) {
            print("\nRound " + round + ":");
            executeRound(attacker, defender);

            if (!defender.isAlive()) {
                break;
            }

            // Reroll abilities for the next round if per-round mode is enabled
            if (perRoundAbility) {
                attacker.resetAbility();
                defender.resetAbility();
            }

            // Swap roles for next round
            Character temp = attacker;
            attacker = defender;
            defender = temp;
            round++;
        }

        Character winner = character1.isAlive() ? character1 : character2;
        print("\n" + winner.getName() + " won!");
        return winner;
    }

    private void executeRound(Character attacker, Character defender) {
        print(attacker.getName() + " attacks");

        int healthBefore = defender.getHealth();
        int damage = calculateDamage(attacker, defender);
        defender.takeDamage(damage);

        // Check for Second Wind activation after taking damage
        checkSecondWind(defender, healthBefore);

        print(defender.getName() + " has " + defender.getHealth() + " health");
    }

    private int calculateDamage(Character attacker, Character defender) {
        int attackPower = attacker.getAttackPower();
        int defensePower = defender.getDefensePower();

        // Check for Power Strike in attacker's ability
        boolean powerStrikeActivated = attacker.getAbility() == AbilityType.POWER_STRIKE
                && attacker.getAbility().tryActivate();
        if (powerStrikeActivated) {
            print(attacker.getName() + " activates " + AbilityType.POWER_STRIKE.getDisplayName());
            attackPower = (int) (attackPower * POWER_STRIKE_MULTIPLIER);
        }

        // Check for Damage Reduction in defender's ability
        boolean damageReductionActivated = defender.getAbility() == AbilityType.DAMAGE_REDUCTION
                && defender.getAbility().tryActivate();
        if (damageReductionActivated) {
            print(defender.getName() + " activates " + AbilityType.DAMAGE_REDUCTION.getDisplayName());
        }

        if (!powerStrikeActivated && !damageReductionActivated) {
            print("No ability activated");
        }

        // Calculate raw damage
        int rawDamage = Math.max(0, attackPower - defensePower);

        // Apply damage reduction if activated
        if (damageReductionActivated) {
            rawDamage = (int) (rawDamage * DAMAGE_REDUCTION_MULTIPLIER);
        }

        return rawDamage;
    }

    private void checkSecondWind(Character defender, int healthBefore) {
        int healthAfter = defender.getHealth();
        if (defender.getAbility() == AbilityType.SECOND_WIND
                // ASSUMPTION 1: we can not head a dead character
                // ASSUMPTION 2: "Second Wind" works even if the character had health lower than 30 before attack
                && healthAfter > 0
                && healthAfter < SECOND_WIND_THRESHOLD
                && defender.getAbility().tryActivate()) {
            print(defender.getName() + " activates " + AbilityType.SECOND_WIND.getDisplayName());
            defender.heal(SECOND_WIND_HEAL);
        }
    }

    private void print(String message) {
        if (!silent) {
            System.out.println(message);
        }
    }
}
