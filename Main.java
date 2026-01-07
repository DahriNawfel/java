import Personnages.Personnage;
import tools.Function;
public class Main {
    public static void main(String[] args) {

        Function function = new Function();
        
        System.out.println("Combien de personnages voulez-vous créer pour le tournoi ? (minimum 4)");
        int nbPersonnages = function.InputInt();
        
        if (nbPersonnages < 4) {
            System.out.println("Il faut au moins 4 personnages pour un tournoi!");
            return;
        }
        
        Personnage[] personnages = new Personnage[nbPersonnages];
        
        for (int i = 0; i < nbPersonnages; i++) {
            System.out.println("\n=== Création du personnage " + (i + 1) + " ===");
            personnages[i] = function.createPersonnage();
            if (personnages[i] == null) {
                System.out.println("Échec de création. Arrêt du programme.");
                return;
            }
        }
        
        System.out.println("\n\n=== FICHES DES PARTICIPANTS ===");
        for (int i = 0; i < nbPersonnages; i++) {
            System.out.println("\nPersonnage " + (i + 1) + ":");
            System.out.println(personnages[i].fiche());
        }
        
        Personnage vainqueur = function.tournoi(personnages);
        
        if (vainqueur != null) {
            System.out.println("\nLe tournoi est terminé ! " + vainqueur.getNom() + " est le grand champion!");
        }
    }
}
