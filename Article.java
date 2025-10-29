
public class Article extends Document {
    private String auteur;

    public Article(String titre, int numeroId, int nombrePages, String auteur) {
        super(titre, numeroId, nombrePages);
        this.auteur = auteur;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    @Override
    public String getType() {
        return "Article";
    }

    @Override
    public void edition() {
        System.out.println("Type: " + getType());
        System.out.println("Titre: " + getTitre());
        System.out.println("Numéro ID: " + getNumeroId());
        System.out.println("Nombre de pages: " + getNombrePages());
        System.out.println("Auteur: " + auteur);
        System.out.println("------------------------");
    }
}