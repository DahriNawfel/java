
package Personnages;

public class Mage extends Personnage implements Lanceur {
    private int mana;

    @Override
    public void attaque(Personnage cible) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        int degats;
        if (this.mana >= this.getForce()) {
            degats = this.getForce() * 2;
            this.mana -= degats;
            System.out.println(this.getNom() + " lance un sort sur " + cible.getNom() + " et inflige " + degats + " dégâts!");
            System.out.println(this.getNom() + " perd " + degats + " mana. Mana restant: " + this.mana);
        } else {
            degats = this.getForce() / 2;
            System.out.println(this.getNom() + " n'a pas assez de mana et attaque au corps-à-corps " + cible.getNom() + " avec " + degats + " dégâts!");
        }
        
        cible.setVie(cible.getVie() - degats);
        if (cible.getVie() < 0) {
            cible.setVie(0);
        }
        System.out.println(cible.getNom() + " a maintenant " + cible.getVie() + " points de vie.");
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = Math.max(50, Math.min(100, mana));
    }

    @Override
    public void setForce(int force) {
        this.force = Math.max(1, Math.min(10, force));
    }

    @Override
    public String fiche() {
        return super.fiche() + " - Mana : " + this.mana + " points\n";
    }

    @Override
    public void attaqueADistance(Personnage cible) {
        if (this.mana >= this.getForce() * 3) {
            int degats = this.getForce() * 3;
            this.mana -= degats;
            System.out.println(this.getNom() + " lance un puissant sort à distance sur " + cible.getNom() + " et inflige " + degats + " dégâts!");
            System.out.println(this.getNom() + " perd " + degats + " mana. Mana restant: " + this.mana);
            cible.setVie(cible.getVie() - degats);
            if (cible.getVie() < 0) {
                cible.setVie(0);
            }
            System.out.println(cible.getNom() + " a maintenant " + cible.getVie() + " points de vie.");
        } else {
            System.out.println(this.getNom() + " n'a pas assez de mana pour attaquer à distance!");
        }
    }
}