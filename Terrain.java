package ds22;
//super(0) appelle le constructeur de la classe Carte.
//switch convertit la lettre de couleur en mot complet.
//toString() décrit le terrain en texte.
public class Terrain extends Carte {
    private char couleur;  // B, b, n, r, v

    public Terrain(char couleur) {
        super(0);  // le coût d’un terrain est toujours 0
        this.couleur = couleur;
        System.out.println("Un nouveau terrain.");
    }

    public String toString() {
        String coul = "";
        switch (couleur) {
            case 'B': coul = "Blanc"; break;
            case 'b': coul = "Bleu"; break;
            case 'n': coul = "Noir"; break;
            case 'r': coul = "Rouge"; break;
            case 'v': coul = "Vert"; break;
        }
        return "Un terrain " + coul;
    }
}
