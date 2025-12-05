package JEE_TP_POO_SIMO_KENGNE_JORDAN;

public class Enseignant extends Membre {
    private String departement;

    public Enseignant(String id, String nom, String email, String departement) {
        super(id, nom, email);
        this.departement = departement;
    }

    @Override
    public int getNombreMaxEmprunts() {
        return 5;
    }

    @Override
    public int getDureeEmprunt() {
        return 30;
    }

    @Override
    public void afficherInfo() {
        System.out.println("ENSEIGNANT");
        System.out.println("ID : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Email : " + email);
        System.out.println("Département : " + departement);
        System.out.println("------------------------------");
    }
}
