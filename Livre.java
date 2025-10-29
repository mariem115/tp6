
public class Livre extends Article {
    private String editeur;

    public Livre(String titre, int numeroId, int nombrePages, String auteur, String editeur) {
        super(titre, numeroId, nombrePages, auteur);
        this.editeur = editeur;
    }

    public String getEditeur() {
        return editeur;
    }

    public void setEditeur(String editeur) {
        this.editeur = editeur;
    }

    @Override
    public String getType() {
        return "Livre";
    }

    @Override
    public void edition() {
        System.out.println("Type: " + getType());
        System.out.println("Titre: " + getTitre());
        System.out.println("Numéro ID: " + getNumeroId());
        System.out.println("Nombre de pages: " + getNombrePages());
        System.out.println("Auteur: " + getAuteur());
        System.out.println("Éditeur: " + editeur);
        System.out.println("------------------------");
    }
}