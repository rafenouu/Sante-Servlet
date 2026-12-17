package model;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import util.UtilDB;

public class Patient {

    private int id;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String lieuNaissance;
    private String genre;
    private Integer contact;
    private Long cin;
    private String adresse;
    private List<Consultation> listConsultations;

    // >>>>>>>>>>>> CONSTRUCTORS

    public Patient(int id) {
        this.id = id;
    }

    public Patient() {
    }

    public Patient(String nom, String prenom, Date dateNaissance, String lieuNaissance,
            String genre, Integer contact, Long cin, String adresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.genre = genre;
        this.contact = contact;
        this.cin = cin;
        this.adresse = adresse;
    }

    // GETTERS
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

    public Integer getContact() {
        return contact;
    }

    public Long getCin() {
        return cin;
    }

    public String getAdresse() {
        return adresse;
    }

    public List<Consultation> getListConsultations() {
        return listConsultations;
    }

    // SETTERS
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
        Date date = null;
        try {
            date = new SimpleDateFormat("yyyy-MM-dd").parse(dateNaissance);
        } catch (Exception e) {
        }
        this.dateNaissance = date;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setContact(Integer contact) {
        this.contact = contact;
    }

    public void setCin(Long cin) {
        this.cin = cin;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setListConsultations(List<Consultation> listConsultations) {
        this.listConsultations = listConsultations;
    }
    // >>>>>>>>>>>> AUTRE METHODES

    public void afficher() {
        System.out.println("--------------------------------");
        System.out.println("ID             : " + getId());
        System.out.println("Nom            : " + getNom());
        System.out.println("Prénom         : " + getPrenom());

        String date = new SimpleDateFormat("yyyy-MM-dd").format(getDateNaissance());
        System.out.println("Date naissance : " + date);

        System.out.println("Lieu naissance : " + getLieuNaissance());
        System.out.println("Genre          : " + getGenre());
        System.out.println("Contact        : " + getContact());
        System.out.println("CIN            : " + getCin());
        System.out.println("Adresse        : " + getAdresse());
        System.out.println("--------------------------------");
    }

    // >>>>>>>>>>>> SAVE/REMOVE METHODS

    public void save() throws Exception {
        String sql = "INSERT INTO patients (nom, prenom, dateNaissance, lieuNaissance, genre, contact, cin, adresse) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql);
            ps.setString(1, getNom());
            ps.setString(2, getPrenom());

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateNaissance = sdf.format(getDateNaissance());
            ps.setString(3, dateNaissance);

            ps.setString(4, getLieuNaissance());
            ps.setString(5, getGenre());
            if (getCin() != null) {
                ps.setInt(6, getContact());
            } else {
                ps.setNull(6, 0);
            }
            if (getCin() != null) {
                ps.setLong(7, getCin());
            } else {
                ps.setNull(7, 0);
            }
            ps.setString(8, getAdresse());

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

    public void remove() throws Exception {
        String sql = "delete from patients where id = ?";

        Connection c = null;
        PreparedStatement p = null;

        try {
            c = UtilDB.getConnection();
            c.setAutoCommit(false);

            p = c.prepareStatement(sql);
            p.setInt(1, this.getId());
            p.execute();

            c.commit();
        } catch (Exception e) {
            if (c != null) {
                c.rollback();
            }
            throw new Exception(
                    "( " + getId() + " - " + getNom() + " )" + " ne peux pas etre supprimer : " + e.getMessage());
        }
    }

    // >>>>>>>>>>>> FIND METHODS

    public static List<Patient> findAll() throws Exception {
        String sql = "SELECT id, nom, prenom, dateNaissance, lieuNaissance, genre, contact, cin, adresse FROM patients";

        List<Patient> listPatient = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = UtilDB.getConnection();
            conn.setAutoCommit(false);

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Patient p = new Patient();

                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));
                p.setDateNaissance(rs.getDate("dateNaissance"));
                p.setLieuNaissance(rs.getString("lieuNaissance"));
                p.setGenre(rs.getString("genre"));
                if (rs.getString("contact") != null)
                    p.setContact(rs.getInt("contact"));
                if (rs.getString("cin") != null)
                    p.setCin(rs.getLong("cin"));
                p.setAdresse(rs.getString("adresse"));

                listPatient.add(p);
            }

            conn.commit();
            return listPatient;
        } catch (Exception e) {
            if (conn != null)
                conn.rollback();
            throw e;
        } finally {
            UtilDB.closeAll(conn, ps, rs);
        }
    }

    public void findById() throws Exception {
        String sql = "SELECT id, nom, prenom, dateNaissance, lieuNaissance, genre, contact, cin, adresse FROM patients where id = ?";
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
                setNom(rs.getString("nom"));
                setPrenom(rs.getString("prenom"));
                setDateNaissance(rs.getDate("dateNaissance"));
                setLieuNaissance(rs.getString("lieuNaissance"));
                setGenre(rs.getString("genre"));
                if (rs.getString("contact") != null)
                    setContact(rs.getInt("contact"));
                if (rs.getString("cin") != null)
                    setCin(rs.getLong("cin"));
                setAdresse(rs.getString("adresse"));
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
}
