package services;

import entities.Departement;
import entities.Employe;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap {

    private Map<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }

    public Map<Employe, Departement> getAffectations() {
        return affectations;
    }

    public void setAffectations(Map<Employe, Departement> affectations) {
        this.affectations = affectations;
    }

    // 2. Affectation d'un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (e != null && d != null) {
            affectations.put(e, d);
        }
    }

    // 3. Affichage des affectations
    public void afficherEmployesEtDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation enregistrée.");
            return;
        }
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + "  ===>  " + entry.getValue());
        }
    }

    // 4. Suppression d'un employé
    public void supprimerEmploye(Employe e) {
        affectations.remove(e);
    }

    // 5. Suppression d'une affectation précise
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        affectations.remove(e, d);
    }

    // 6. Affichage de la liste des employés
    public void afficherEmployes() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun employé dans les affectations.");
            return;
        }
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Affichage de la liste des départements
    public void afficherDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun département dans les affectations.");
            return;
        }
        for (Departement d : affectations.values()) {
            System.out.println(d);
        }
    }

    // 8. Recherche d'un employé
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // 9. Recherche d'un département
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // 10. Tri des employés selon leur identifiant
    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> treeMap = new TreeMap<>(new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                return Integer.compare(e1.getId(), e2.getId());
            }
        });
        treeMap.putAll(affectations);
        return treeMap;
    }
}
