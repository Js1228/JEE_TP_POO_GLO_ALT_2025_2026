package JEE_TP_POO_SIMO_KENGNE_JORDAN;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bibliotheque b = new Bibliotheque("BU ENSPD");

        b.ajouterLivre(new Livre("001", "Java", "Martin", 2019));
        b.ajouterLivre(new Livre("002", "Python", "Rossum", 2015));
        b.ajouterLivre(new Livre("003", "C++", "Bjarne", 2012));

        b.inscrireMembre(new Etudiant("E1", "Paul", "paul@mail.com", "Informatique"));
        b.inscrireMembre(new Enseignant("T1", "Dr Fouda", "fouda@mail.com", "Maths"));

        int choix = -1;

        do {
            System.out.println("====================================");
            System.out.println("         BIBLIOTHEQUE ENSPD");
            System.out.println("====================================");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Inscrire un membre");
            System.out.println("3. Effectuer un emprunt");
            System.out.println("4. Retourner un livre");
            System.out.println("5. Rechercher un livre");
            System.out.println("6. Afficher livres disponibles");
            System.out.println("7. Afficher statistiques");
            System.out.println("0. Quitter");
            System.out.println("====================================");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Veuillez entrer un nombre valide !");
                continue;
            }

            switch (choix) {

                case 1:
                    System.out.println("\n--- AJOUT D'UN LIVRE ---");
                    System.out.print("ISBN : "); String isbn = sc.nextLine();
                    System.out.print("Titre : "); String titre = sc.nextLine();
                    System.out.print("Auteur : "); String auteur = sc.nextLine();
                    System.out.print("Année : "); int annee = Integer.parseInt(sc.nextLine());
                    b.ajouterLivre(new Livre(isbn, titre, auteur, annee));
                    System.out.println("Livre ajouté !");
                    break;

                case 2:
                    System.out.println("\n--- INSCRIPTION ---");
                    System.out.println("1. Étudiant");
                    System.out.println("2. Enseignant");
                    System.out.print("Type : ");
                    int type = Integer.parseInt(sc.nextLine());

                    System.out.print("ID : "); String id = sc.nextLine();
                    System.out.print("Nom : "); String nom = sc.nextLine();
                    System.out.print("Email : "); String email = sc.nextLine();

                    if (type == 1) {
                        System.out.print("Filière : "); 
                        String filiere = sc.nextLine();
                        b.inscrireMembre(new Etudiant(id, nom, email, filiere));
                    } else {
                        System.out.print("Département : "); 
                        String dep = sc.nextLine();
                        b.inscrireMembre(new Enseignant(id, nom, email, dep));
                    }

                    System.out.println("Membre inscrit !");
                    break;

                case 3:
                    System.out.println("\n--- EMPRUNT ---");
                    System.out.print("ISBN : "); String is2 = sc.nextLine();
                    System.out.print("ID membre : "); String idm = sc.nextLine();
                    System.out.print("Date (JJ/MM/AAAA) : "); String date = sc.nextLine();
                    b.effectuerEmprunt(is2, idm, date);
                    break;

                case 4:
                    System.out.println("\n--- RETOUR ---");
                    System.out.print("ISBN du livre : "); 
                    String isr = sc.nextLine();
                    if (b.retournerLivre(isr)) {
                        System.out.println("Livre retourné !");
                    } else {
                        System.out.println("Aucun emprunt trouvé.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- RECHERCHE ---");
                    System.out.print("Titre : ");
                    String t = sc.nextLine();
                    Livre lv = b.rechercherLivreParTitre(t);
                    if (lv != null) lv.afficherDetails();
                    else System.out.println("Livre introuvable.");
                    break;

                case 6:
                    System.out.println("\n--- LIVRES DISPONIBLES ---");
                    b.afficherLivresDisponibles();
                    break;

                case 7:
                    System.out.println("\n--- STATISTIQUES ---");
                    b.afficherStatistiques();
                    break;

                case 0:
                    System.out.println("Fermeture...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

            System.out.println();

        } while (choix != 0);

        sc.close();
    }
}
