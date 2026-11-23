package main;

import entities.Departement;
import entities.Employe;
import services.AffectationHashMap;

import java.util.Map;
import java.util.TreeMap;

public class MainAffectation {
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("GESTION DES AFFECTATIONS EMPLOYÉS–DÉPARTEMENTS (PROSIT 10)");
        System.out.println("===============================================================");

        // 1. Instanciation de AffectationHashMap
        AffectationHashMap gestionAffectation = new AffectationHashMap();

        // Création des employés
        Employe emp1 = new Employe(103, "Ben Ali", "Ahmed", "Informatique", 2);
        Employe emp2 = new Employe(101, "Trabelsi", "Sami", "RH", 1);
        Employe emp3 = new Employe(105, "Gharbi", "Mouna", "Informatique", 1);
        Employe emp4 = new Employe(102, "Bouazizi", "Karim", "Finance", 3);

        // Création des départements
        Departement depInfo = new Departement(1, "Informatique", 25);
        Departement depRH = new Departement(2, "Ressources Humaines", 10);
        Departement depFinance = new Departement(3, "Finance", 15);
        Departement depMarketing = new Departement(4, "Marketing", 12);

        // 2 & 3.b : Affectation et affichage
        System.out.println("\n--- 2 & 3.b : Ajout et affichage des affectations initiales ---");
        gestionAffectation.ajouterEmployeDepartement(emp1, depInfo);
        gestionAffectation.ajouterEmployeDepartement(emp2, depRH);
        gestionAffectation.ajouterEmployeDepartement(emp3, depInfo);
        gestionAffectation.ajouterEmployeDepartement(emp4, depFinance);

        gestionAffectation.afficherEmployesEtDepartements();

        // 3.c : Tenter d'ajouter un même employé dans deux départements distincts
        System.out.println("\n--- 3.c : Test d'affectation d'un même employé à un autre département ---");
        System.out.println("Tentative de réaffectation de emp1 (id 103, Ben Ali) vers 'Marketing'...");
        gestionAffectation.ajouterEmployeDepartement(emp1, depMarketing);
        System.out.println("Affichage après nouvelle affectation de emp1 :");
        gestionAffectation.afficherEmployesEtDepartements();
        System.out.println("-> Constat : La clé étant unique (basée sur equals/hashCode d'Employe), la nouvelle valeur remplace l'ancienne.");
        System.out.println("             L'employé n'est affecté qu'à un seul département à la fois.");

        // 6. Affichage de la liste des employés
        System.out.println("\n--- 6. Liste des employés affectés ---");
        gestionAffectation.afficherEmployes();

        // 7. Affichage de la liste des départements
        System.out.println("\n--- 7. Liste des départements associés ---");
        gestionAffectation.afficherDepartements();

        // 8. Recherche d'un employé
        System.out.println("\n--- 8. Recherche d'un employé ---");
        Employe empInexistant = new Employe(999, "Inconnu", "X", "N/A", 0);
        System.out.println("Recherche emp2 (id 101, Trabelsi) : " + gestionAffectation.rechercherEmploye(emp2));
        System.out.println("Recherche empInexistant (id 999)  : " + gestionAffectation.rechercherEmploye(empInexistant));

        // 9. Recherche d'un département
        System.out.println("\n--- 9. Recherche d'un département ---");
        Departement depInexistant = new Departement(99, "Logistique", 5);
        System.out.println("Recherche depFinance : " + gestionAffectation.rechercherDepartement(depFinance));
        System.out.println("Recherche depInexistant : " + gestionAffectation.rechercherDepartement(depInexistant));

        // 10. Tri des employés selon leur identifiant (TreeMap)
        System.out.println("\n--- 10. Tri des employés selon leur ID (TreeMap) ---");
        TreeMap<Employe, Departement> treeMap = gestionAffectation.trierMap();
        for (Map.Entry<Employe, Departement> entry : treeMap.entrySet()) {
            System.out.println("ID " + entry.getKey().getId() + " - " + entry.getKey().getNom() + " ===> " + entry.getValue().getNomDepartement());
        }

        // 5. Suppression d'une affectation précise
        System.out.println("\n--- 5. Suppression d'une affectation précise ---");
        System.out.println("Tentative de suppression emp3 avec un mauvais département (depRH) :");
        gestionAffectation.supprimerEmployeEtDepartement(emp3, depRH);
        System.out.println("Recherche emp3 toujours présent : " + gestionAffectation.rechercherEmploye(emp3));

        System.out.println("Suppression emp3 avec son bon département (depInfo) :");
        gestionAffectation.supprimerEmployeEtDepartement(emp3, depInfo);
        System.out.println("Recherche emp3 après suppression : " + gestionAffectation.rechercherEmploye(emp3));

        // 4. Suppression d'un employé
        System.out.println("\n--- 4. Suppression d'un employé (emp2) ---");
        gestionAffectation.supprimerEmploye(emp2);
        System.out.println("Recherche emp2 après suppression : " + gestionAffectation.rechercherEmploye(emp2));

        System.out.println("\n--- Affichage final des affectations ---");
        gestionAffectation.afficherEmployesEtDepartements();
    }
}
