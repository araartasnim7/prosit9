public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ben Ahmed", "Informatique", 3);
        Employe e2 = new Employe(2, "Sara", "Trabelsi", "Finance", 2);
        Employe e3 = new Employe(3, "Ahmed", "Khaled", "Informatique", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("\nListe initiale :");
        societe.displayEmploye();


        System.out.println("\nRecherche par nom 'Sara' : " + societe.rechercherEmploye("Sara"));


        System.out.println("\nTri par ID :");
        societe.trierEmployeParId();
        societe.displayEmploye();


        System.out.println("\nTri par département puis grade puis nom :");
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();


        System.out.println("\nEmployés du département Informatique :");
        for (Employe e : societe.rechercherParDepartement("Informatique")) {
            System.out.println(e);
        }

        System.out.println("\nSuppression de l'employé Ali...");
        societe.supprimerEmploye(e1);
        societe.displayEmploye();
    }
}
