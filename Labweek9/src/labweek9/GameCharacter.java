/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek9;

/**
 *
 * @author SILA SUDE
 */
public abstract class GameCharacter {
     private String name;
    private int level;
    private int health;
    private int maxHealth;

    public GameCharacter(String name, int level, int maxHealth) {
        this.name = name;

        if (level < 1 || level > 100) {
            System.out.println("Warning: Invalid level (" + level + ") for '" + name + "'. Setting to 1.");
            this.level = 1;
        } else {
            this.level = level;
        }

        if (maxHealth < 1 || maxHealth > 100) {
            System.out.println("Warning: Invalid maxHealth (" + maxHealth + ") for '" + name + "'. Setting to 100.");
            this.maxHealth = 100;
        } else {
            this.maxHealth = maxHealth;
        }

        this.health = this.maxHealth;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    protected void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > this.maxHealth) {
            this.health = this.maxHealth;
        } else {
            this.health = health;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int takeDamage(int damage) {
        if (damage < 0) {
            damage = 0;
        }
        int previousHealth = this.health;
        setHealth(this.health - damage);
        return previousHealth - this.health;
    }

    public int restoreHealth(int amount) {
        if (!isAlive() || amount <= 0) {
            return 0;
        }
        int previousHealth = this.health;
        setHealth(this.health + amount);
        return this.health - previousHealth;
    }

    public abstract String getCharacterInfo();

    public abstract int calculatePower();
}
