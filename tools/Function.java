package tools;

import Personnages.Guerrier;
import Personnages.Mage;
import Personnages.Personnage;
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


    public Personnage createPersonnage() {
        System.out.println("Création d'un personnage:");
        System.out.println("Choisissez le métier (1- Guerrier, 2- Mage):");
        int choixMetier = InputInt();
        System.out.println("Entrez le nom du personnage:");
        String nom = InputString();
        System.out.println("Entrez la force du personnage:");
        int force = InputInt();
        System.out.println("Entrez la vie du personnage:");
        int vie = InputInt();

        if (choixMetier == 1) {
            System.out.println("Entrez l'armure du guerrier:");
            int armure = InputInt();
            return createGuerrier(nom, force, vie, armure);
        } else if (choixMetier == 2) {
            System.out.println("Entrez le mana du mage:");
            int mana = InputInt();
            return createMage(nom, force, vie, mana);
        } else {
            System.out.println("Métier invalide. Création annulée.");
            return null;
        }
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
