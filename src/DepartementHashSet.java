import java.util.*;
import java.util.stream.Collectors;

class DepartementHashSet implements IDepartement<Departement> {
    private HashSet<Departement> departements;

    public DepartementHashSet() {
        this.departements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement departement) {
        if (departements.add(departement)) {
            System.out.println("Département ajouté avec succès : " + departement.getNomDepartement());
        } else {
            System.out.println("Le département existe déjà.");
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement dept : departements) {
            if (dept.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                System.out.println("Département trouvé : " + dept);
                return true;
            }
        }
        System.out.println("Département non trouvé : " + nomDepartement);
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement departement) {
        if (departements.contains(departement)) {
            System.out.println("Département trouvé : " + departement);
            return true;
        }
        System.out.println("Département non trouvé.");
        return false;
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        if (departements.remove(departement)) {
            System.out.println("Département supprimé avec succès : " + departement.getNomDepartement());
        } else {
            System.out.println("Département introuvable, suppression impossible.");
        }
    }

    @Override
    public void afficherDepartements() {
        if (departements.isEmpty()) {
            System.out.println("Aucun département à afficher.");
        } else {
            System.out.println("=== Liste des Départements ===");
            for (Departement dept : departements) {
                System.out.println(dept);
            }
        }
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> listeTrie = new ArrayList<>(departements);
        listeTrie.sort(Comparator.comparingInt(Departement::getId));

        System.out.println("=== Départements triés par ID ===");
        for (Departement dept : listeTrie) {
            System.out.println(dept);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> listeTrie = new ArrayList<>(departements);
        listeTrie.sort(Comparator
                .comparing(Departement::getNomDepartement)
                .thenComparingInt(Departement::getNombreEmployes));

        System.out.println("=== Départements triés par Nom et Nombre d'Employés ===");
        for (Departement dept : listeTrie) {
            System.out.println(dept);
        }
    }
}

