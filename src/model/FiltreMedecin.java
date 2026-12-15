package model;

public class FiltreMedecin {
    public FiltreMedecin() {
    }

    String nom;
    int[] idSpecialites;

    public FiltreMedecin(String nom, int[] idSpecialites) {
        this.nom = nom;
        this.idSpecialites = idSpecialites;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int[] getSpecialite() {
        return idSpecialites;
    }

    public void setSpecialite(int[] idSpecialites) {
        this.idSpecialites = idSpecialites;
    }
}
