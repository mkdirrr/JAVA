package services;

import entities.Departement;
import interfaces.IDepartement;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements;

    public DepartementHashSet() {
        this.departements = new HashSet<>();
    }

    public Set<Departement> getDepartements() {
        return departements;
    }

    public void setDepartements(Set<Departement> departements) {
        this.departements = departements;
    }

    @Override
    public void ajouterDepartement(Departement departement) {
        if (departement != null) {
            departements.add(departement);
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        if (nomDepartement == null) {
            return false;
        }
        for (Departement d : departements) {
            if (d.getNomDepartement() != null && d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement departement) {
        return departements.contains(departement);
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        departements.remove(departement);
    }

    @Override
    public void afficherDepartements() {
        if (departements.isEmpty()) {
            System.out.println("Aucun département enregistré.");
            return;
        }
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        // Utilise l'ordre naturel défini par Comparable<Departement> (sur l'id)
        TreeSet<Departement> trieParId = new TreeSet<>(departements);
        if (trieParId.isEmpty()) {
            System.out.println("Aucun département à afficher.");
            return;
        }
        for (Departement d : trieParId) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        // Tri personnalisé : nom du département, puis nombre d'employés
        Comparator<Departement> comparator = new Comparator<Departement>() {
            @Override
            public int compare(Departement d1, Departement d2) {
                int compNom = 0;
                if (d1.getNomDepartement() != null && d2.getNomDepartement() != null) {
                    compNom = d1.getNomDepartement().compareToIgnoreCase(d2.getNomDepartement());
                } else if (d1.getNomDepartement() != null) {
                    compNom = 1;
                } else if (d2.getNomDepartement() != null) {
                    compNom = -1;
                }
                if (compNom != 0) {
                    return compNom;
                }

                int compNbr = Integer.compare(d1.getNombreEmployes(), d2.getNombreEmployes());
                if (compNbr != 0) {
                    return compNbr;
                }

                // Pour éviter que TreeSet n'écrase deux départements distincts ayant même nom et même nombre d'employés
                return Integer.compare(d1.getId(), d2.getId());
            }
        };

        TreeSet<Departement> trieParNomEtNbr = new TreeSet<>(comparator);
        trieParNomEtNbr.addAll(departements);
        if (trieParNomEtNbr.isEmpty()) {
            System.out.println("Aucun département à afficher.");
            return;
        }
        for (Departement d : trieParNomEtNbr) {
            System.out.println(d);
        }
    }
}
