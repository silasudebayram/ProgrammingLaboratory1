/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek9;

/**
 *
 * @author SILA SUDE
 */
public class Healer extends GameCharacter implements Supporter {
    private int healAmount;

    public Healer(String name, int level, int maxHealth, int healAmount) {
        super(name, level, maxHealth);
        this.healAmount = Math.max(0, healAmount);
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public int calculatePower() {
        return getLevel() * 5 + healAmount;
    }

   
    public int heal(GameCharacter target) {
        if (!isAlive()) {
            System.out.println(getName() + " cannot heal because it is defeated.");
            return 0;
        }
        if (target == null || !target.isAlive()) {
            System.out.println("Target is invalid or defeated and cannot be healed.");
            return 0;
        }
        int restored = healAmount + getLevel();
        return target.restoreHealth(restored);
    }

    @Override
    public String getCharacterInfo() {
        return String.format("[Healer] %s | Level: %d | HP: %d/%d | HealAmount: %d | Power: %d | Alive: %b",
                getName(), getLevel(), getHealth(), getMaxHealth(), healAmount, calculatePower(), isAlive());
    }
}