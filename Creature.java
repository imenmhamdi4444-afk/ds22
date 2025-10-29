package ds22;
//On initialise les caractéristiques d’une créature.
public class Creature extends Carte {
    private String nom;
    private int degats;
    private int vie;

    public Creature(int cout, String nom, int degats, int vie) {
        super(cout); // on appelle le constructeur de Carte
        this.nom = nom;
        this.degats = degats;
        this.vie = vie;
        System.out.println("Une nouvelle créature.");
    }

    public String toString() {
        return "Une créature " + nom + " " + degats + "/" + vie;
    }
}
