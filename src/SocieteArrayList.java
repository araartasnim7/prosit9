import java.util.*;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {

    private List<Employe> listeEmployes = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        listeEmployes.add(e);
        System.out.println(" Employé ajouté : " + e);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : listeEmployes) {
            if (e.getNom().equalsIgnoreCase(nom))
                return true;
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe e) {
        return listeEmployes.contains(e);
    }

    @Override
    public void supprimerEmploye(Employe e) {
        if (listeEmployes.remove(e))
            System.out.println(" Employé supprimé : " + e);
        else
            System.out.println(" Employé introuvable !");
    }

    @Override
    public void displayEmploye() {
        if (listeEmployes.isEmpty()) {
            System.out.println(" Aucun employé à afficher.");
        } else {
            System.out.println(" Liste des employés :");
            for (Employe e : listeEmployes)
                System.out.println(e);
        }
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(listeEmployes);
        System.out.println(" Employés triés par ID !");
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Comparator<Employe> comparator = Comparator
                .comparing(Employe::getNomDepartement)
                .thenComparing(Employe::getGrade)
                .thenComparing(Employe::getNom);
        listeEmployes.sort(comparator);
        System.out.println(" Employés triés par Département, Grade et Nom !");
    }

    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> resultat = new ArrayList<>();
        for (Employe e : listeEmployes) {
            if (e.getNomDepartement().equalsIgnoreCase(nomDepartement))
                resultat.add(e);
        }
        return resultat;
    }
}
