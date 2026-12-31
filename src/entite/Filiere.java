package entite;

import java.io.Serializable;

public class Filiere implements Serializable {

    // Meme valeur dans ServeurTCP et ClientTCP, sinon InvalidClassException
    private static final long serialVersionUID = 1L;

    private int idf;
    private String nomf;

    public Filiere() {
    }

    public Filiere(int idf, String nomf) {
        this.idf = idf;
        this.nomf = nomf;
    }

    public int getIdf() {
        return idf;
    }

    public void setIdf(int idf) {
        this.idf = idf;
    }

    public String getNomf() {
        return nomf;
    }

    public void setNomf(String nomf) {
        this.nomf = nomf;
    }

    @Override
    public String toString() {
        return "Filiere{idf=" + idf + ", nomf=" + nomf + "}";
    }
}
