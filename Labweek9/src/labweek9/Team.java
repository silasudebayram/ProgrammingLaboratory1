/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek9;

/**
 *
 * @author SILA SUDE
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Team {
    private String teamName;
    private ArrayList<GameCharacter> members;

    public Team(String teamName) {
        this.teamName = teamName;
        this.members = new ArrayList<>();
    }

    public List<GameCharacter> getMembers() {
        return members;
    }

    public boolean addCharacter(GameCharacter character) {
        if (character == null) {
            System.out.println("Cannot add null character.");
            return false;
        }
        if (findByName(character.getName()) != null) {
            System.out.println("Error: A character named '" + character.getName() + "' already exists in the team.");
            return false;
        }
        members.add(character);
        return true;
    }

    public boolean removeCharacter(String name) {
        Iterator<GameCharacter> iterator = members.iterator();
        while (iterator.hasNext()) {
            GameCharacter c = iterator.next();
            if (c.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("'" + c.getName() + "' removed from the team.");
                return true;
            }
        }
        System.out.println("Character '" + name + "' not found in the team.");
        return false;
    }

    public GameCharacter findByName(String name) {
        for (GameCharacter c : members) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public void attackAll(GameCharacter target) {
        if (target == null || !target.isAlive()) {
            System.out.println("Target is invalid or already defeated.");
            return;
        }
        for (GameCharacter member : members) {
            if (member.isAlive() && member instanceof Attacker) {
                int dealt = ((Attacker) member).attack(target);
                System.out.println("  -> " + member.getName() + " attacked " + target.getName() + " for " + dealt + " damage");
            }
        }
    }

    public void healTeam() {
        for (GameCharacter member : members) {
            if (member.isAlive() && member instanceof Supporter) {
                GameCharacter lowestTarget = null;
                double lowestRatio = Double.MAX_VALUE;

                for (GameCharacter candidate : members) {
                    if (candidate.isAlive()) {
                        double ratio = (double) candidate.getHealth() / candidate.getMaxHealth();
                        if (ratio < lowestRatio) {
                            lowestRatio = ratio;
                            lowestTarget = candidate;
                        }
                    }
                }

                if (lowestTarget != null) {
                    int healed = ((Supporter) member).heal(lowestTarget);
                    System.out.println("  -> " + member.getName() + " healed " + lowestTarget.getName() + " for +" + healed + " HP");
                }
            }
        }
    }

    public int getTotalPower() {
        int total = 0;
        for (GameCharacter member : members) {
            if (member.isAlive()) {
                total += member.calculatePower();
            }
        }
        return total;
    }

    public void displayTeam() {
        System.out.println("=== Team: " + teamName + " | Total Alive Power: " + getTotalPower() + " ===");
        if (members.isEmpty()) {
            System.out.println("No members in the team.");
            return;
        }
        for (GameCharacter member : members) {
            System.out.println("  " + member.getCharacterInfo());
        }
    }
}
