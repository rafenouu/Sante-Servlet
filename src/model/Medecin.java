package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import util.UtilDB;

public class Medecin {

    private int id;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String lieuNaissance;
    private String genre;
    private List<Specialite> listSpecialites;
    private List<Consultation> listConsultations;

    // Constructeur

    public Medecin(int id) {
        this.id = id;
    }

    public Medecin() {
    }

    public Medecin(String nom, String prenom, Date dateNaissance, String lieuNaissance,
            String genre, List<Specialite> listSpecialites) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.genre = genre;
        this.listSpecialites = listSpecialites;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public String getGenre() {
        return genre;
    }

    public List<Specialite> getListSpecialites() {
        return listSpecialites;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        Date dateNaissanceOfficiel = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            dateNaissanceOfficiel = sdf.parse(dateNaissance);
        } catch (Exception e) {
        }
        this.dateNaissance = dateNaissanceOfficiel;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setListSpecialites(List<Specialite> listSpecialites) {
        this.listSpecialites = listSpecialites;
    }

    // Méthode Nangatahana

    public void save() throws Exception {
        String sql = "INSERT INTO medecins (nom, prenom, dateNaissance, lieuNaissance, genre) "
                + "VALUES (?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, getNom());
            ps.setString(2, getPrenom());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateNaissance = sdf.format(getDateNaissance());
            ps.setString(3, dateNaissance);
            ps.setString(4, getLieuNaissance());
            ps.setString(5, getGenre());
            ps.execute();

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                setId(rs.getInt(1));
            }

            for (Specialite specialite : listSpecialites) {
                Specialite.saveMedecinSpecialite(this.getId(), specialite.getId(), conn);
            }

            conn.commit();
        } catch (Exception e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            UtilDB.closeAll(conn, ps, rs);
        }
    }

    public static List<Medecin> findAll() throws Exception {
        String sql = "SELECT id, nom, prenom, dateNaissance, lieuNaissance, genre FROM medecins";

        List<Medecin> listMedecin = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Medecin m = new Medecin();

                m.setId(rs.getInt("id"));
                m.setNom(rs.getString("nom"));
                m.setPrenom(rs.getString("prenom"));
                m.setDateNaissance(rs.getDate("dateNaissance"));
                m.setLieuNaissance(rs.getString("lieuNaissance"));
                m.setGenre(rs.getString("genre"));

                List<Specialite> listSpecialites = m.findAllSpecialites(conn);
                m.setListSpecialites(listSpecialites);

                listMedecin.add(m);
                m.afficher();
            }

            conn.commit();
            return listMedecin;
        } catch (Exception e) {
            if (conn != null)
                conn.rollback();
            throw e;
        } finally {
            UtilDB.closeAll(conn, ps, rs);
        }
    }

    public void findById() throws Exception {
        String sqlMedecin = "SELECT id, nom, prenom, dateNaissance, lieuNaissance, genre FROM medecins where id = ?";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sqlMedecin);
            ps.setInt(1, getId());
            rs = ps.executeQuery();
            if (rs.next()) {
                setId(rs.getInt("id"));
                setNom(rs.getString("nom"));
                setPrenom(rs.getString("prenom"));
                setDateNaissance(rs.getDate("dateNaissance"));
                setLieuNaissance(rs.getString("lieuNaissance"));
                setGenre(rs.getString("genre"));

                List<Specialite> listSpecialites = this.findAllSpecialites(conn);
                setListSpecialites(listSpecialites);
                afficher();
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

    public static List<Medecin> findWithFilter(FiltreMedecin filtre) throws Exception {
        String sql = "SELECT m.id, m.nom, m.prenom, m.dateNaissance, m.lieuNaissance, m.genre, s.id, s.libelle " +
                "FROM medecins m " +
                "left join medecins_specialites ms on m.id = ms.medecin_id " +
                "left join specialites s on ms.specialite_id = s.id " +
                "where 1=1 ";

        String nomMedecin = filtre.getNom();
        int[] idSpecialite = filtre.getSpecialite();
        
        if (nomMedecin != null) {
            sql += "And nom = '" + nomMedecin + "' ";
        }
        if (idSpecialite != null) {
            int taille = idSpecialite.length;
            sql += "AND ms.specialite_id in (";
            for (int i = 0; i < taille; i++) {
                sql += idSpecialite[i];
                if (i < taille - 1) {
                    sql += ", ";
                } else if (i == taille - 1) {
                sql+=") ";                }
            }
        }
        
        System.out.println(sql);
        sql += "Group by m.id Order by m.id";
        List<Medecin> listMedecins = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Medecin m = new Medecin();

                m.setId(rs.getInt("id"));
                m.setNom(rs.getString("nom"));
                m.setPrenom(rs.getString("prenom"));
                m.setDateNaissance(rs.getDate("dateNaissance"));
                m.setLieuNaissance(rs.getString("lieuNaissance"));
                m.setGenre(rs.getString("genre"));

                List<Specialite> listSpecialites = m.findAllSpecialites(conn);
                m.setListSpecialites(listSpecialites);

                listMedecins.add(m);
            }
            return listMedecins;
        } catch (Exception e) {
            throw new Exception(sql);
        } finally {
            UtilDB.closeAll(conn, ps, rs);
        }

    }

    public void afficher() {
        System.out.println("ID : " + this.id);
        System.out.println("Nom : " + this.nom);
        System.out.println("Prénom : " + this.prenom);
        System.out.println("Date de naissance : " + this.dateNaissance);
        System.out.println("Lieu de naissance : " + this.lieuNaissance);
        System.out.println("Genre : " + this.genre);

        System.out.print("Spécialités : ");
        if (this.listSpecialites == null || this.listSpecialites.isEmpty()) {
            System.out.println("Aucune");
        } else {
            for (int i = 0; i < this.listSpecialites.size(); i++) {
                System.out.print(this.listSpecialites.get(i).getLibelle());
                if (i < this.listSpecialites.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    public List<Specialite> findAllSpecialites(Connection c) throws Exception {
        String sql = "SELECT s.id, libelle FROM specialites s join medecins_specialites ms on s.id=ms.specialite_id where medecin_id = ?";
        List<Specialite> listSpecialites = new ArrayList<>();

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = c.prepareStatement(sql);
            ps.setInt(1, getId());
            rs = ps.executeQuery();
            while (rs.next()) {
                listSpecialites.add(new Specialite(rs.getInt("id"), rs.getString("libelle")));
            }

        } catch (Exception e) {
            throw e;
        } finally {
            UtilDB.closeAll(null, ps, rs);
        }

        return listSpecialites;
    }

    public List<Consultation> getListConsultations() {
        return listConsultations;
    }

    public void setListConsultations(List<Consultation> listConsultations) {
        this.listConsultations = listConsultations;
    }

}
