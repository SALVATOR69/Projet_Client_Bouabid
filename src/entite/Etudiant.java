package entite;

import java.io.Serializable;

public class Etudiant implements Serializable {

    // Meme valeur dans ServeurTCP et ClientTCP, sinon InvalidClassException
    private static final long serialVersionUID = 1L;

    private int idetd;
    private String nom;
    private String prenom;
    private Filiere f;

    public Etudiant() {
    }

    public Etudiant(int idetd, String nom, String prenom, Filiere f) {
        this.idetd = idetd;
        this.nom = nom;
        this.prenom = prenom;
        this.f = f;
    }

    public int getIdetd() {
        return idetd;
    }

    public void setIdetd(int idetd) {
        this.idetd = idetd;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Filiere getF() {
        return f;
    }

    public void setF(Filiere f) {
        this.f = f;
    }

    @Override
    public String toString() {
        return "Etudiant{idetd=" + idetd + ", nom=" + nom + ", prenom=" + prenom + ", f=" + f + "}";
    }
}
