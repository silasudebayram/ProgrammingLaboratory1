/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek9;

/**
 *
 * @author SILA SUDE
 */
public class Mage extends GameCharacter implements Attacker, Supporter {
    private int mana;

    public Mage(String name, int level, int maxHealth, int mana) {
        super(name, level, maxHealth);
        this.mana = Math.max(0, mana);
    }

    public int getMana() {
        return mana;
    }

    @Override
    public int calculatePower() {
        return getLevel() * 8 + mana;
    }

    @Override
    public int attack(GameCharacter target) {
        if (!isAlive()) {
            System.out.println(getName() + " cannot attack because it is defeated.");
            return 0;
        }
        if (target == null || !target.isAlive()) {
            System.out.println("Target is invalid or already defeated.");
            return 0;
        }
        int manaCost = 20;
        if (mana < manaCost) {
            System.out.println(getName() + " does not have enough mana to attack.");
            return 0;
        }
        int powerBeforeSpend = calculatePower();
        mana -= manaCost;
        int damageDealt = powerBeforeSpend / 3;
        return target.takeDamage(damageDealt);
    }

    @Override
    public int heal(GameCharacter target) {
        if (!isAlive()) {
            System.out.println(getName() + " cannot heal because it is defeated.");
            return 0;
        }
        if (target == null || !target.isAlive()) {
            System.out.println("Target is invalid or defeated and cannot be healed.");
            return 0;
        }
        int manaCost = 15;
        if (mana < manaCost) {
            System.out.println(getName() + " does not have enough mana to heal.");
            return 0;
        }
        mana -= manaCost;
        int healAmount = getLevel() * 2;
        return target.restoreHealth(healAmount);
    }

    @Override
    public String getCharacterInfo() {
        return String.format("[Mage] %s | Level: %d | HP: %d/%d | Mana: %d | Power: %d | Alive: %b",
                getName(), getLevel(), getHealth(), getMaxHealth(), mana, calculatePower(), isAlive());
    }
}