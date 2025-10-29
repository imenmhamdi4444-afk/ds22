package ds22;

public class Jeu {
    private Carte[] tabCartes;  // tableau de cartes
    private int nb;             // nombre de cartes actuellement

    public Jeu(int taille) {
        tabCartes = new Carte[taille];
        nb = 0;
    }

    public void ajouter(Carte c) {
        if (nb < tabCartes.length) {
            tabCartes[nb] = c;
            nb++;
        } else {
            System.out.println("Le jeu est plein !");
        }
    }

    public void afficher() {
        for (int i = 0; i < nb; i++) {
            if (tabCartes[i] != null)
                System.out.println(tabCartes[i].toString());
        }
    }

    public void jouer() {
        System.out.println("Je joue une carte...");
        if (nb > 0) {
            Carte carteJouee = tabCartes[0];
            System.out.println("La carte jouée est :");
            System.out.println(carteJouee.toString());
            // on décale les cartes vers la gauche
            for (int i = 1; i < nb; i++) {
                tabCartes[i - 1] = tabCartes[i];
            }
            nb--; // on diminue le nombre de cartes
            tabCartes[nb] = null; // la dernière devient vide
        } else {
            System.out.println("Aucune carte à jouer !");
        }
    }
}
