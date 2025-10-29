
public class Bibliotheque {
    private Document[] listdoc; 
    private int nombreDocuments; 
    private int capacite; 
    
    public Bibliotheque(int capacite) {
        this.capacite = capacite;
        this.listdoc = new Document[capacite];
        this.nombreDocuments = 0;
    }
    
    public int getCapacite() {
        return capacite;
    }
    
    public int getNombreDocument() {
        return nombreDocuments;
    }
    
    public void ajoutDoc(Document d) {
        if (nombreDocuments >= capacite) {
            System.out.println("Erreur: La bibliothèque est pleine!");
            return;
        }
        
        for (int i = 0; i < nombreDocuments; i++) {
            if (listdoc[i].getNumeroId() == d.getNumeroId()) {
                System.out.println("Erreur: Un document avec ce numéro ID existe déjà!");
                return;
            }
        }
        
        int position = 0;
        while (position < nombreDocuments && 
               listdoc[position].getNumeroId() < d.getNumeroId()) {
            position++;
        }
        
        for (int i = nombreDocuments; i > position; i--) {
            listdoc[i] = listdoc[i - 1];
        }
        
        listdoc[position] = d;
        nombreDocuments++;
        System.out.println("Document ajouté avec succès!");
    }
    

    public void supprimDoc(int num) {
        int position = -1;
        for (int i = 0; i < nombreDocuments; i++) {
            if (listdoc[i].getNumeroId() == num) {
                position = i;
                break;
            }
        }
        
        if (position == -1) {
            System.out.println("Erreur: Aucun document trouvé avec ce numéro ID!");
            return;
        }
        
        for (int i = position; i < nombreDocuments - 1; i++) {
            listdoc[i] = listdoc[i + 1];
        }
        
        listdoc[nombreDocuments - 1] = null;
        nombreDocuments--;
        System.out.println("Document supprimé avec succès!");
    }
    
    public void inventaireDoc() {
        System.out.println("=== INVENTAIRE DE LA BIBLIOTHÈQUE ===");
        System.out.println("Nombre de documents: " + nombreDocuments + "/" + capacite);
        System.out.println("=====================================");
        
        if (nombreDocuments == 0) {
            System.out.println("Aucun document dans la bibliothèque.");
            return;
        }
        
        for (int i = 0; i < nombreDocuments; i++) {
            listdoc[i].edition();
        }
    }
    
    public Bibliotheque listeLivre() {
        Bibliotheque bibLivres = new Bibliotheque(capacite);
        
        for (int i = 0; i < nombreDocuments; i++) {
            if (listdoc[i] instanceof Livre) {
                bibLivres.ajoutDoc(listdoc[i]);
            }
        }
        
        return bibLivres;
    }
    
    public Bibliotheque listeArticle() {
        Bibliotheque bibArticles = new Bibliotheque(capacite);
        
        for (int i = 0; i < nombreDocuments; i++) {
            if (listdoc[i] instanceof Article && !(listdoc[i] instanceof Livre)) {
                bibArticles.ajoutDoc(listdoc[i]);
            }
        }
        
        return bibArticles;
    }
    
    public Bibliotheque listeDocsimples() {
        Bibliotheque bibDocs = new Bibliotheque(capacite);
        
        for (int i = 0; i < nombreDocuments; i++) {
            if (listdoc[i].getClass() == Document.class) {
                bibDocs.ajoutDoc(listdoc[i]);
            }
        }
        
        return bibDocs;
    }
    
    public Bibliotheque listePeriodique() {
        Bibliotheque bibPeriodiques = new Bibliotheque(capacite);
        
        for (int i = 0; i < nombreDocuments; i++) {
            if (listdoc[i] instanceof Periodique) {
                bibPeriodiques.ajoutDoc(listdoc[i]);
            }
        }
        
        return bibPeriodiques;
    }
}