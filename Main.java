import Personnages.Personnage;
import tools.Function;
public class Main {
    public static void main(String[] args) {

        Function function = new Function();
        Personnage personnage1 = function.createPersonnage();
        Personnage personnage2 = function.createPersonnage();

        if (personnage1 != null && personnage2 != null) {
            System.out.println("\nFiche du personnage 1:");
            System.out.println(personnage1.fiche());

            System.out.println("Fiche du personnage 2:");
            System.out.println(personnage2.fiche());

            System.out.println("Début du combat:");
            function.combat(personnage1, personnage2);
        } else {
            System.out.println("La création des personnages a échoué.");
        }
    }
}
