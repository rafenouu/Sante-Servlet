package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import util.UtilDB;

public class Specialite {
    int id;
    String libelle;

    public Specialite() {
    }

    public Specialite(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public void afficher() {
        System.out.println("--------------------------------");
        System.out.println("ID             : " + getId());
        System.out.println("libelle            : " + getLibelle());
        System.out.println("--------------------------------");
    }

    public void findById() throws Exception {
        String sql = "SELECT id, libelle FROM specialites where id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql);
            ps.setInt(1, getId());
            rs = ps.executeQuery();

            if (rs.next()) {
                setId(rs.getInt("id"));
                setLibelle(rs.getString("libelle"));
            }

            conn.commit();
        } catch (Exception e) {
            if (conn != null)
                conn.rollback();
            throw e;
        } finally {
            UtilDB.closeAll(conn, ps, rs);
        }
    }

    public static List<Specialite> findAll() throws Exception {
        String sql = "SELECT id, libelle FROM specialites";

        List<Specialite> listSpecialite = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Specialite s = new Specialite();

                s.setId(rs.getInt("id"));
                s.setLibelle((rs.getString("libelle")));

                listSpecialite.add(s);
            }
            conn.commit();
            return listSpecialite;
        } catch (Exception e) {
            if (conn != null)
                conn.rollback();
            throw e;
        } finally {
            UtilDB.closeAll(conn, ps, rs);
        }
    }

    public void save() throws Exception {
        String sql = "INSERT INTO specialites (libelle) VALUES (?)";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql);
            ps.setString(1, getLibelle());
            ps.execute();

            conn.commit();
        } catch (Exception e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            UtilDB.closeAll(conn, ps, null);
        }
    }
}