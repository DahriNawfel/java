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
        guerrier.setVie(vie);
        guerrier.setArmure(armure);
        return guerrier;
    }

    public Mage createMage(String nom, int force, int vie, int mana) {
        Mage mage = new Mage();
        mage.setNom(nom);
        mage.setMetier("Mage");
        mage.setForce(force);
        mage.setVie(vie);
        mage.setMana(mana);
        return mage;
    }

    public Archer createArcher(String nom, int force, int vie, int armure) {
        Archer archer = new Archer();
        archer.setNom(nom);
        archer.setMetier("Archer");
        archer.setForce(force);
        archer.setVie(vie);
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
    
    
}
