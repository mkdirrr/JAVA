package main;

import entities.Departement;
import services.DepartementHashSet;

public class MainDepartement {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("APPLICATION DE GESTION DES DÉPARTEMENTS (PROSIT 9)");
        System.out.println("==================================================");

        DepartementHashSet gestionDept = new DepartementHashSet();

        // 1. Création de départements
        Departement d1 = new Departement(3, "Informatique", 25);
        Departement d2 = new Departement(1, "Ressources Humaines", 10);
        Departement d3 = new Departement(4, "Finance", 15);
        Departement d4 = new Departement(2, "Marketing", 12);
        Departement d5 = new Departement(5, "Informatique", 40); // Même nom que d1, nombre d'employés et ID différents

        // 2. Ajout des départements
        System.out.println("\n--- 1. Ajout des départements ---");
        gestionDept.ajouterDepartement(d1);
        gestionDept.ajouterDepartement(d2);
        gestionDept.ajouterDepartement(d3);
        gestionDept.ajouterDepartement(d4);
        gestionDept.ajouterDepartement(d5);

        // Tentative d'ajout d'un doublon selon equals (même id et même nom)
        Departement doublon = new Departement(1, "Ressources Humaines", 99);
        System.out.println("Ajout d'un doublon (id 1, 'Ressources Humaines') :");
        gestionDept.ajouterDepartement(doublon);

        // 3. Affichage des départements
        System.out.println("\n--- 2. Liste des départements enregistrés (HashSet) ---");
        gestionDept.afficherDepartements();

        // 4. Recherche par nom
        System.out.println("\n--- 3. Recherche par nom de département ---");
        System.out.println("Recherche 'Informatique' : " + gestionDept.rechercherDepartement("Informatique"));
        System.out.println("Recherche 'Logistique'   : " + gestionDept.rechercherDepartement("Logistique"));

        // 5. Recherche par objet Departement
        System.out.println("\n--- 4. Recherche par objet Departement ---");
        Departement dRecherche = new Departement(1, "Ressources Humaines", 10);
        Departement dInexistant = new Departement(99, "Inconnu", 0);
        System.out.println("Recherche d1 (id 3, Informatique) : " + gestionDept.rechercherDepartement(d1));
        System.out.println("Recherche dRecherche (id 1, RH)   : " + gestionDept.rechercherDepartement(dRecherche));
        System.out.println("Recherche dInexistant (id 99)     : " + gestionDept.rechercherDepartement(dInexistant));

        // 6. Tri par ID (Comparable / TreeSet)
        System.out.println("\n--- 5. Tri des départements par ID ---");
        gestionDept.trierDepartementsParId();

        // 7. Tri par nom et nombre d'employés (Comparator / TreeSet)
        System.out.println("\n--- 6. Tri des départements par Nom et Nombre d'employés ---");
        gestionDept.trierDepartementsParNomEtNombreEmployes();

        // 8. Suppression d'un département
        System.out.println("\n--- 7. Suppression du département d4 (Marketing) ---");
        gestionDept.supprimerDepartement(d4);
        System.out.println("Recherche d4 après suppression : " + gestionDept.rechercherDepartement(d4));

        System.out.println("\n--- 8. Liste après suppression ---");
        gestionDept.afficherDepartements();
    }
}
