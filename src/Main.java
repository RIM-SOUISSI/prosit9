public class Main {
    public static void main(String[] args) {
        DepartementHashSet gestion = new DepartementHashSet();
        Departement dept1 = new Departement(1, "Informatique", 50);
        Departement dept2 = new Departement(2, "Ressources Humaines", 20);
        Departement dept3 = new Departement(3, "Finance", 30);
        Departement dept4 = new Departement(4, "Marketing", 25);
        System.out.println("=== Test Ajout ===");
        gestion.ajouterDepartement(dept1);
        gestion.ajouterDepartement(dept2);
        gestion.ajouterDepartement(dept3);
        gestion.ajouterDepartement(dept4);
        gestion.ajouterDepartement(dept1);
        System.out.println("afficher tous les elements");
        gestion.afficherDepartements();
        System.out.println("\n trier par non ");
        gestion.rechercherDepartement("Finance");
        gestion.rechercherDepartement("Logistique");
        System.out.println("\n trier par object");
        gestion.rechercherDepartement(dept2);
        System.out.println("\n trier par id ");
        gestion.trierDepartementsParId();
        System.out.println();
        gestion.trierDepartementsParNomEtNombreEmployes();
        System.out.println("\n=== Test Suppression ===");
        gestion.supprimerDepartement(dept3);
        gestion.afficherDepartements();
    }
}