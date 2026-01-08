
package Personnages;

public class Guerrier extends Personnage {
    private int armure;

    @Override
    public void attaque(Personnage cible) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(this.getNom() + " attaque " + cible.getNom() + " avec une force de " + this.getForce());
        int degats = this.getForce();
        cible.setVie(cible.getVie() - degats);
        if (cible.getVie() < 0) {
            cible.setVie(0);
        }
        System.out.println(cible.getNom() + " a maintenant " + cible.getVie() + " points de vie.");
    }

    public int getArmure() {
        return armure;
    }

    
    public void setArmure(int armure) {
        this.armure = Math.max(1, Math.min(5, armure));
    }
    
    @Override
    public String fiche() {
        return super.fiche() + "- Armure : " + this.armure + " points\n";
    }
}