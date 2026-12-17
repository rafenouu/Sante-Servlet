package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import util.UtilDB;

public class Consultation {
    private int id;
    private Patient patient;
    private Medecin medecin;
    private EtablissementMedical etablissement;
    private Date dateConsultation;
    private String symptome;
    private String diagnostic;
    private double temperature;
    private double poids;
    private double pulsation;
    private double pressionSystolique;
    private double pressionDiastolique;

    // >>>>>>>>>>>> CONSTRUCTORS

    public Consultation() {
    }

    // >>>>>>>>>>>> GETTERS

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public EtablissementMedical getEtablissement() {
        return etablissement;
    }

    public Date getDateConsultation() {
        return dateConsultation;
    }

    public String getSymptome() {
        return symptome;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getPoids() {
        return poids;
    }

    public double getPulsation() {
        return pulsation;
    }

    public double getPressionSystolique() {
        return pressionSystolique;
    }

    public double getPressionDiastolique() {
        return pressionDiastolique;
    }

    // >>>>>>>>>>>> SETTERS

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public void setEtablissement(EtablissementMedical etablissement) {
        this.etablissement = etablissement;
    }

    public void setDateConsultation(Date dateConsultation) {
        this.dateConsultation = dateConsultation;
    }

    public void setDateConsultation(String dateConsultation) {
        try {
            this.dateConsultation = new SimpleDateFormat("yyyy-MM-dd").parse(dateConsultation);
        } catch (Exception e) {
            this.dateConsultation = null;
        }
    }

    public void setSymptome(String symptome) {
        this.symptome = symptome;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public void setPulsation(double pulsation) {
        this.pulsation = pulsation;
    }

    public void setPressionSystolique(double pressionSystolique) {
        this.pressionSystolique = pressionSystolique;
    }

    public void setPressionDiastolique(double pressionDiastolique) {
        this.pressionDiastolique = pressionDiastolique;
    }

    // >>>>>>>>>>>> SAVE METHOD

    public void save() throws Exception {
        String sql = "INSERT INTO consultations (patient_id, medecin_id, etablissement_id, dateConsultation, "
                + "symptome, diagnostic, temperature, poids, pulsation, pressionSystolique, pressionDiastolique) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = UtilDB.getConnection();
            con.setAutoCommit(false);
            ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, getPatient().getId());
            ps.setInt(2, getMedecin().getId());
            ps.setInt(3, getEtablissement().getId());
            ps.setDate(4, new java.sql.Date(getDateConsultation().getTime()));
            ps.setString(5, getSymptome().trim());
            ps.setString(6, getDiagnostic().trim());
            ps.setDouble(7, getTemperature());
            ps.setDouble(8, getPoids());
            ps.setDouble(9, getPulsation());
            ps.setDouble(10, getPressionSystolique());
            ps.setDouble(11, getPressionDiastolique());
            ps.execute();
            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                setId(rs.getInt(1));
            }
            con.commit();
        } catch (Exception e) {
            if (con != null) {
                con.rollback();
            }
            throw e;
        } finally {
            UtilDB.closeAll(con, ps, rs);
        }
    }

    // >>>>>>>>>>>> FIND METHODS

    public void findById() throws Exception {
        String sql = "SELECT c.id, c.dateConsultation, c.symptome, c.diagnostic, c.temperature, c.poids, c.pulsation, "
                + "c.pressionSystolique, c.pressionDiastolique, "
                + "p.id AS patient_id, p.nom AS patient_nom, p.prenom AS patient_prenom, "
                + "m.id AS medecin_id, m.nom AS medecin_nom, m.prenom AS medecin_prenom, "
                + "e.id AS etablissement_id, e.libelle AS etablissement_libelle "
                + "FROM consultations c "
                + "JOIN patients p ON c.patient_id = p.id "
                + "JOIN medecins m ON c.medecin_id = m.id "
                + "JOIN etablissements_medicaux e ON c.etablissement_id = e.id "
                + "WHERE c.id = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = UtilDB.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, getId());
            rs = ps.executeQuery();
            if (!rs.next()) {
                throw new Exception("Consultation introuvable");
            }
            setId(rs.getInt("id"));
            setDateConsultation(rs.getDate("dateConsultation"));
            setSymptome(rs.getString("symptome"));
            setDiagnostic(rs.getString("diagnostic"));
            setTemperature(rs.getDouble("temperature"));
            setPoids(rs.getDouble("poids"));
            setPulsation(rs.getDouble("pulsation"));
            setPressionSystolique(rs.getInt("pressionSystolique"));
            setPressionDiastolique(rs.getInt("pressionDiastolique"));

            Patient p = new Patient();
            p.setId(rs.getInt("patient_id"));
            p.setNom(rs.getString("patient_nom"));
            p.setPrenom(rs.getString("patient_prenom"));
            setPatient(p);

            Medecin m = new Medecin();
            m.setId(rs.getInt("medecin_id"));
            m.setNom(rs.getString("medecin_nom"));
            m.setPrenom(rs.getString("medecin_prenom"));
            setMedecin(m);

            EtablissementMedical e = new EtablissementMedical();
            e.setId(rs.getInt("etablissement_id"));
            e.setLibelle(rs.getString("etablissement_libelle"));
            setEtablissement(e);
        } catch (Exception e) {
            throw e;
        } finally {
            UtilDB.closeAll(con, ps, rs);
        }
    }

    public static List<Consultation> findAll() throws Exception {
        return findWithFilter(new FiltreConsultation());
    }

    public static List<Consultation> findWithFilter(FiltreConsultation filtre) throws Exception {
        List<Consultation> list = new ArrayList<>();

        String sql = "SELECT c.id, c.dateConsultation, c.symptome, c.diagnostic, c.temperature, c.poids, c.pulsation, "
                + "c.pressionSystolique, c.pressionDiastolique, "
                + "p.id AS patient_id, p.nom AS patient_nom, p.prenom AS patient_prenom, "
                + "m.id AS medecin_id, m.nom AS medecin_nom, m.prenom AS medecin_prenom, "
                + "e.id AS etablissement_id, e.libelle AS etablissement_libelle "
                + "FROM consultations c "
                + "JOIN patients p ON c.patient_id = p.id "
                + "JOIN medecins m ON c.medecin_id = m.id "
                + "JOIN etablissements_medicaux e ON c.etablissement_id = e.id "
                + "WHERE 1=1";

        if (filtre != null) {
            if (filtre.getPatientId() != 0) {
                sql += " AND c.patient_id = " + filtre.getPatientId();
            }
            if (filtre.getMedecinId() != 0) {
                sql += " AND c.medecin_id = " + filtre.getMedecinId();
            }
            if (filtre.getEtablissementId() != 0) {
                sql += " AND c.etablissement_id = " + filtre.getEtablissementId();
            }
        }

        sql += " ORDER BY c.id";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = UtilDB.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Consultation c = new Consultation();
                c.setId(rs.getInt("id"));
                c.setDateConsultation(rs.getDate("dateConsultation"));
                c.setSymptome(rs.getString("symptome"));
                c.setDiagnostic(rs.getString("diagnostic"));
                c.setTemperature(rs.getDouble("temperature"));
                c.setPoids(rs.getDouble("poids"));
                c.setPulsation(rs.getDouble("pulsation"));
                c.setPressionSystolique(rs.getInt("pressionSystolique"));
                c.setPressionDiastolique(rs.getInt("pressionDiastolique"));

                Patient p = new Patient();
                p.setId(rs.getInt("patient_id"));
                p.setNom(rs.getString("patient_nom"));
                p.setPrenom(rs.getString("patient_prenom"));
                c.setPatient(p);

                Medecin m = new Medecin();
                m.setId(rs.getInt("medecin_id"));
                m.setNom(rs.getString("medecin_nom"));
                m.setPrenom(rs.getString("medecin_prenom"));
                c.setMedecin(m);

                EtablissementMedical e = new EtablissementMedical();
                e.setId(rs.getInt("etablissement_id"));
                e.setLibelle(rs.getString("etablissement_libelle"));
                c.setEtablissement(e);

                list.add(c);
            }
            return list;
        } catch (Exception e) {
            throw e;
        } finally {
            UtilDB.closeAll(con, ps, rs);
        }
    }

    public static void findByPatient(Patient patient) {
        FiltreConsultation filtre = new FiltreConsultation();
        filtre.setPatientId(patient.getId());
        try {
            List<Consultation> consultations = findWithFilter(filtre);
            patient.setListConsultations(consultations);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void findByMedecin(Medecin medecin) {
        FiltreConsultation filtre = new FiltreConsultation();
        filtre.setPatientId(medecin.getId());
        try {
            List<Consultation> consultations = findWithFilter(filtre);
            medecin.setListConsultations(consultations);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}