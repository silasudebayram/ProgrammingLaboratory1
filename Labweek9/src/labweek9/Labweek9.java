/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labweek9;

/**
 *
 * @author SILA SUDE
 */
public class Labweek9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("--- Invalid Input Tests ---");
        GameCharacter invalidLevelChar = new Warrior("TestWarrior", 150, 120, 10);
        System.out.println(invalidLevelChar.getCharacterInfo());

        Team team = new Team("Heroes");
        Warrior warrior = new Warrior("Arthur", 10, 100, 16);
        Mage mage = new Mage("Merlin", 12, 80, 60);
        Healer healer = new Healer("Elara", 9, 90, 15);

        team.addCharacter(warrior);
        team.addCharacter(mage);
        team.addCharacter(healer);

        team.addCharacter(new Warrior("Arthur", 5, 100, 10));

        Warrior golem = new Warrior("Golem", 15, 100, 20);

        System.out.println("\n--- Initial Status ---");
        team.displayTeam();
        System.out.println("Enemy: " + golem.getCharacterInfo());

        for (int round = 1; round <= 2; round++) {
            System.out.println("\n=== Round " + round + " ===");

            System.out.println("Team attacks enemy:");
            team.attackAll(golem);

            System.out.println("Enemy attacks team:");
            for (GameCharacter member : team.getMembers()) {
                if (member.isAlive() && golem.isAlive()) {
                    int dmg = golem.attack(member);
                    System.out.println("  -> Golem attacked " + member.getName() + " for " + dmg + " damage");
                }
            }

            System.out.println("Team heals itself:");
            team.healTeam();
        }

        System.out.println("\n--- Status After Rounds ---");
        team.displayTeam();
        System.out.println("Enemy: " + golem.getCharacterInfo());

        System.out.println("\n--- Search and Remove ---");
        GameCharacter found = team.findByName("Merlin");
        if (found != null) {
            System.out.println("Found character: " + found.getCharacterInfo());
        }
        team.removeCharacter("Elara");
        team.displayTeam();
    }
    
}
