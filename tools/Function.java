package tools;

import Personnages.Archer;
import Personnages.Guerrier;
import Personnages.Mage;
import Personnages.Personnage;
import Personnages.Race;
import java.util.Scanner;

public class Function {


    public int alea(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public String InputString() {
        System.out.println("Veuillez entrer une valeur:");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        return input;


    }

    public int InputInt() {
        System.out.println("Veuillez entrer un nombre entier:");
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        return input;
    }


    public Guerrier createGuerrier(String nom, int force, int vie, int armure) {
        Guerrier guerrier = new Guerrier();
        guerrier.setNom(nom);
        guerrier.setMetier("Guerrier");
        guerrier.setForce(force);
        guerrier.initVie(vie);
        guerrier.setArmure(armure);
        return guerrier;
    }

    public Mage createMage(String nom, int force, int vie, int mana) {
        Mage mage = new Mage();
        mage.setNom(nom);
        mage.setMetier("Mage");
        mage.setForce(force);
        mage.initVie(vie);
        mage.setMana(mana);
        return mage;
    }

    public Archer createArcher(String nom, int force, int vie, int armure) {
        Archer archer = new Archer();
        archer.setNom(nom);
        archer.setMetier("Archer");
        archer.setForce(force);
        archer.initVie(vie);
        archer.setArmure(armure);
        return archer;
    }


    public Personnage createPersonnage() {
        System.out.println("Création d'un personnage:");
        System.out.println("Choisissez le métier (1- Guerrier, 2- Mage, 3- Archer):");
        int choixMetier = InputInt();
        System.out.println("Entrez le nom du personnage:");
        String nom = InputString();
        
        System.out.println("Choisissez la race:");
        System.out.println("1- Humain, 2- Nain, 3- Elfe, 4- Orc, 5- Gobelin, 6- Hobbit");
        int choixRace = InputInt();
        Race race;
        switch (choixRace) {
            case 1: race = Race.HUMAIN; break;
            case 2: race = Race.NAIN; break;
            case 3: race = Race.ELFE; break;
            case 4: race = Race.ORC; break;
            case 5: race = Race.GOBELIN; break;
            case 6: race = Race.HOBBIT; break;
            default: 
                System.out.println("Race invalide. Humain par défaut.");
                race = Race.HUMAIN;
        }
        
        System.out.println("Entrez la force du personnage:");
        int force = InputInt();
        System.out.println("Entrez la vie du personnage:");
        int vie = InputInt();

        Personnage personnage = null;
        if (choixMetier == 1) {
            System.out.println("Entrez l'armure du guerrier:");
            int armure = InputInt();
            personnage = createGuerrier(nom, force, vie, armure);
        } else if (choixMetier == 2) {
            System.out.println("Entrez le mana du mage:");
            int mana = InputInt();
            personnage = createMage(nom, force, vie, mana);
        } else if (choixMetier == 3) {
            System.out.println("Entrez l'armure de l'archer:");
            int armure = InputInt();
            personnage = createArcher(nom, force, vie, armure);
        } else {
            System.out.println("Métier invalide. Création annulée.");
            return null;
        }
        
        if (personnage != null) {
            personnage.setRace(race);
        }
        return personnage;
    }


    public void combat(Personnage p1, Personnage p2) {
        System.out.println("Le combat commence entre " + p1.getNom() + " et " + p2.getNom() + "!");
        while (p1.getVie() > 0 && p2.getVie() > 0) {
            p1.attaque(p2);
            if (p2.getVie() <= 0) {
                System.out.println(p2.getNom() + " a été vaincu!");
                break;
            }
            p2.attaque(p1);
            if (p1.getVie() <= 0) {
                System.out.println(p1.getNom() + " a été vaincu!");
            }
        }
    }
    
    public Personnage tournoi(Personnage[] participants) {
        if (participants == null || participants.length == 0) {
            System.out.println("Aucun participant au tournoi!");
            return null;
        }
        
        if (participants.length == 1) {
            System.out.println("Un seul participant, " + participants[0].getNom() + " remporte le tournoi par défaut!");
            return participants[0];
        }
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      DÉBUT DU TOURNOI      ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Participants: " + participants.length);
        for (int i = 0; i < participants.length; i++) {
            System.out.println((i + 1) + ". " + participants[i].getNom() + " (" + participants[i].getMetier() + ")");
        }
        
        Personnage[] combattants = participants;
        int tour = 1;
        
        while (combattants.length > 1) {
            System.out.println("\n========== TOUR " + tour + " ==========");
            int nbDuels = combattants.length / 2;
            Personnage[] vainqueurs = new Personnage[nbDuels + (combattants.length % 2)];
            
            int indexVainqueur = 0;
            for (int i = 0; i < combattants.length - 1; i += 2) {
                System.out.println("\n--- Duel " + (i / 2 + 1) + " ---");
                combat(combattants[i], combattants[i + 1]);
                
                if (combattants[i].getVie() > 0) {
                    vainqueurs[indexVainqueur] = combattants[i];
                    System.out.println("✅ " + combattants[i].getNom() + " remporte le duel!");
                    combattants[i].restaurerVie();
                    System.out.println(combattants[i].getNom() + " restaure sa vie à " + combattants[i].getVie() + " points.");
                } else {
                    vainqueurs[indexVainqueur] = combattants[i + 1];
                    System.out.println("✅ " + combattants[i + 1].getNom() + " remporte le duel!");
                    combattants[i + 1].restaurerVie();
                    System.out.println(combattants[i + 1].getNom() + " restaure sa vie à " + combattants[i + 1].getVie() + " points.");
                }
                indexVainqueur++;
            }
            
            if (combattants.length % 2 == 1) {
                vainqueurs[indexVainqueur] = combattants[combattants.length - 1];
                System.out.println("\n" + combattants[combattants.length - 1].getNom() + " est exempt ce tour.");
            }
            
            combattants = vainqueurs;
            tour++;
        }
        
        System.out.println("\n\n╔════════════════════════════════════════╗");
        System.out.println("║  🏆 VAINQUEUR DU TOURNOI 🏆  ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(combattants[0].fiche());
        
        return combattants[0];
    }
    
    
}
