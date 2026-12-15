package test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import model.FiltreMedecin;
import model.Medecin;
import model.Specialite;

public class Main {

    public static void main(String[] args) {
        String nom = null;
        int[] idSpecialite = {1};
        FiltreMedecin filtreMedecin = new FiltreMedecin(null, idSpecialite);

        try {
            List<Medecin> listMedecins = Medecin.findWithFilter(filtreMedecin);
            for(Medecin medecin :listMedecins){
                medecin.afficher();
            }
        } catch (Exception e) {
            System.out.println("e");
        }
    }
}
