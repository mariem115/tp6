
public class Document {
    private String titre;
    private int numeroId;
    private int nombrePages;

    public Document(String titre, int numeroId, int nombrePages) {
        this.titre = titre;
        this.numeroId = numeroId;
        this.nombrePages = nombrePages;
    }
    
    public String getTitre() {
        return titre;
    }
    
    public int getNumeroId() {
        return numeroId;
    }
    
    public int getNombrePages() {
        return nombrePages;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public void setNumeroId(int numeroId) {
        this.numeroId = numeroId;
    }
    
    public void setNombrePages(int nombrePages) {
        this.nombrePages = nombrePages;
    }
    
 
    public String getType() {
        return "Document";
    }
    

    public void edition() {
        System.out.println("Type: " + getType());
        System.out.println("Titre: " + titre);
        System.out.println("Numéro ID: " + numeroId);
        System.out.println("Nombre de pages: " + nombrePages);
        System.out.println("------------------------");
    }
}