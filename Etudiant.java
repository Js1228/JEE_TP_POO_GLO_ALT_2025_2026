package JEE_TP_POO_SIMO_KENGNE_JORDAN;

public class Etudiant extends Membre {
    private String filiere;

    public Etudiant(String id, String nom, String email, String filiere) {
        super(id, nom, email);
        this.filiere = filiere;
    }

    @Override
    public int getNombreMaxEmprunts() {
        return 3;
    }

    @Override
    public int getDureeEmprunt() {
        return 14;
    }

    @Override
    public void afficherInfo() {
        System.out.println("ETUDIANT");
        System.out.println("ID : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Email : " + email);
        System.out.println("Filière : " + filiere);
        System.out.println("------------------------------");
    }
}
