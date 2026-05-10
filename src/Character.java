import abilities.AbilityType;

import java.util.Objects;
import java.util.Random;

public class Character {
    private static final int MIN_ATTACK = 15;
    private static final int MAX_ATTACK = 20;

    private static final int MIN_DEFENSE = 10;
    private static final int MAX_DEFENSE = 15;

    private static final int INITIAL_HEALTH = 100;

    private static final Random random = new Random();

    private int health;
    private final int attackPower;
    private final int defensePower;
    private AbilityType ability;
    private final String name;

    public Character(String name) {
        this.name = name;
        this.health = INITIAL_HEALTH;
        this.attackPower = random.nextInt(MAX_ATTACK - MIN_ATTACK + 1) + MIN_ATTACK;
        this.defensePower = random.nextInt(MAX_DEFENSE - MIN_DEFENSE + 1) + MIN_DEFENSE;
        this.ability = AbilityType.getRandomAbility();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getDefensePower() {
        return defensePower;
    }

    public AbilityType getAbility() {
        return ability;
    }

    public void resetAbility() {
        this.ability = AbilityType.getRandomAbility();
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    public void heal(int amount) {
        this.health += amount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return health == character.health && attackPower == character.attackPower
                && defensePower == character.defensePower;
    }

    @Override
    public int hashCode() {
        return Objects.hash(health, attackPower, defensePower);
    }

    @Override
    public String toString() {
        return name + ": attack = " + attackPower + ", defense = " + defensePower;
    }
}
