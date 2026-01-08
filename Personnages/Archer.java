package Personnages;

public class Archer extends Guerrier implements Lanceur {

    @Override
    public void attaqueADistance(Personnage cible) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(this.getNom() + " tire une flèche sur " + cible.getNom() + "!");
        int degats = (int) (this.getForce() * 1.5);
        cible.setVie(cible.getVie() - degats);
        if (cible.getVie() < 0) {
            cible.setVie(0);
        }
        System.out.println(cible.getNom() + " subit " + degats + " dégâts et a maintenant " + cible.getVie() + " points de vie.");
    }

    @Override
    public String fiche() {
        return super.fiche();
    }
}
