package Personnages;


abstract public class Personnage {
    protected String nom;
    protected String metier;
    protected int force;
    protected int vie;
    protected int vieMax;
    protected Race race;
    

    public String fiche() {
        String fiche = "╔══════════════════════════════════════════════╗\n" + 
                        "║               Fiche personnage               ║  \n" +
                        "╚══════════════════════════════════════════════╝\n" +
                        " - Nom : " + this.nom + "\n" +
                        " - Métier : " + this.metier + "\n" +
                        " - Race : " + this.race + "\n" +
                        " - Force :  " + this.force + " points\n" +
                        " - Vie : " + this.vie + " points\n";
        return fiche;
    }

    abstract public void attaque(Personnage cible);


    public String getNom() {
        return nom;
    }
    public String getMetier() {
        return metier;
    }
    public int getForce() {
        return force;
    }
    public int getVie() {
        return vie;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setMetier(String metier) {
        this.metier = metier;
    }
    public void setForce(int force) {
        this.force = Math.max(1, Math.min(20, force));
    }
    public void initVie(int vie) {
        this.vie = Math.max(50, Math.min(200, vie));
        this.vieMax = this.vie;
    }


    public void setVie(int vie) {
        this.vie = vie;
    }

    
    public Race getRace() {
        return race;
    }
    public void setRace(Race race) {
        this.race = race;
    }
    
    public void restaurerVie() {
        this.vie = this.vieMax;
    }   
}