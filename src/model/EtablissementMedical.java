package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import util.UtilDB;

public class EtablissementMedical {

    private int id;
    private String libelle;

    public EtablissementMedical() {
    }

    public EtablissementMedical(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    // >>>>>>>>>>>> FIND METHODS

    public static List<EtablissementMedical> findAll() throws Exception {
        String sql = "SELECT id, libelle FROM etablissements_medicaux ORDER BY libelle";
        List<EtablissementMedical> list = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = UtilDB.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new EtablissementMedical(rs.getInt("id"), rs.getString("libelle")));
            }
            return list;
        } finally {
            UtilDB.closeAll(con, ps, rs);
        }
    }
}
