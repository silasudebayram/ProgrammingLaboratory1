/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek9;

/**
 *
 * @author SILA SUDE
 */
public class Warrior extends GameCharacter implements Attacker {
    private int armor;

    public Warrior(String name, int level, int maxHealth, int armor) {
        super(name, level, maxHealth);
        this.armor = Math.max(0, armor);
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public int calculatePower() {
        return getLevel() * 10 + armor * 2;
    }

    @Override
    public int takeDamage(int damage) {
        if (damage < 0) {
            damage = 0;
        }
        int reducedDamage = damage - (armor / 2);
        int actualIncomingDamage = Math.max(1, reducedDamage);
        return super.takeDamage(actualIncomingDamage);
    }

    public int attack(GameCharacter target) {
        if (!isAlive()) {
            System.out.println(getName() + " cannot attack because it is defeated.");
            return 0;
        }
        if (target == null || !target.isAlive()) {
            System.out.println("Target is invalid or already defeated.");
            return 0;
        }
        int damageDealt = calculatePower() / 4;
        return target.takeDamage(damageDealt);
    }

    @Override
    public String getCharacterInfo() {
        return String.format("[Warrior] %s | Level: %d | HP: %d/%d | Armor: %d | Power: %d | Alive: %b",
                getName(), getLevel(), getHealth(), getMaxHealth(), armor, calculatePower(), isAlive());
    }
}