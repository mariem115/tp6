
public class TestBibliotheque {

    public static void main(String[] args) {
        System.out.println("=== TEST DU SYSTÈME DE GESTION DE BIBLIOTHÈQUE ===\n");
        Bibliotheque maBibliotheque = new Bibliotheque(10);

        afficherSeparateur();
        System.out.println("1. Création d'une bibliothèque (capacité: 10)");
        System.out.println("Capacité: " + maBibliotheque.getCapacite());
        System.out.println("Nombre de documents: " + maBibliotheque.getNombreDocument());
        System.out.println();
        System.out.println("2. Création de différents documents:");

        Document doc1 = new Document("Guide d'utilisation", 101, 50);
        Document doc2 = new Document("Manuel technique", 105, 200);

        Article art1 = new Article("Introduction à Java", 102, 25, "Jean Dupont");
        Article art2 = new Article("Programmation Objet", 107, 40, "Marie Martin");

        Livre livre1 = new Livre("Java pour les nuls", 103, 300, "Paul Durand", "Éditions Tech");
        Livre livre2 = new Livre("Algorithmes avancés", 106, 450, "Sophie Blanc", "Éditions Info");

        Periodique per1 = new Periodique("Journal Informatique", 104, 80, "Mensuel");
        Periodique per2 = new Periodique("Tech Weekly", 108, 60, "Hebdomadaire");

        System.out.println("Documents créés avec succès!\n");

        afficherSeparateur();
        System.out.println("3. Ajout des documents à la bibliothèque:");
        maBibliotheque.ajoutDoc(doc1);
        maBibliotheque.ajoutDoc(art1);
        maBibliotheque.ajoutDoc(livre1);
        maBibliotheque.ajoutDoc(per1);
        maBibliotheque.ajoutDoc(doc2);
        maBibliotheque.ajoutDoc(livre2);
        maBibliotheque.ajoutDoc(art2);
        maBibliotheque.ajoutDoc(per2);
        System.out.println();

        afficherSeparateur();
        System.out.println("4. Inventaire complet de la bibliothèque:");
        maBibliotheque.inventaireDoc();
        System.out.println();

        afficherSeparateur();
        System.out.println("5. Test de suppression du document ID 105:");
        maBibliotheque.supprimDoc(105);
        System.out.println("Nombre de documents après suppression: " + maBibliotheque.getNombreDocument());
        System.out.println();

        System.out.println("6. Liste des livres seulement:");
        Bibliotheque bibLivres = maBibliotheque.listeLivre();
        bibLivres.inventaireDoc();
        System.out.println();

        System.out.println("7. Liste des articles seulement:");
        Bibliotheque bibArticles = maBibliotheque.listeArticle();
        bibArticles.inventaireDoc();
        System.out.println();

        System.out.println("8. Liste des documents simples seulement:");
        Bibliotheque bibDocs = maBibliotheque.listeDocsimples();
        bibDocs.inventaireDoc();
        System.out.println();

        System.out.println("9. Liste des périodiques seulement:");
        Bibliotheque bibPeriodiques = maBibliotheque.listePeriodique();
        bibPeriodiques.inventaireDoc();
        System.out.println();
        afficherSeparateur();
        System.out.println("10. Tests d'erreurs:");

        System.out.println("- Tentative d'ajout d'un document avec ID existant (103):");
        Document docErreur = new Document("Document test", 103, 10);
        maBibliotheque.ajoutDoc(docErreur);

        System.out.println("- Tentative de suppression d'un document inexistant (999):");
        maBibliotheque.supprimDoc(999);

        afficherSeparateur();
        System.out.println("\n=== FIN DES TESTS ===");
    }

    private static void afficherSeparateur() {
        System.out.println("----------------------------------------");
    }
}