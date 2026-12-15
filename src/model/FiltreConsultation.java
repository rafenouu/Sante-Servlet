package model;

public class FiltreConsultation {

    private int patientId;
    private int medecinId;
    private int etablissementId;

    public FiltreConsultation() {
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getMedecinId() {
        return medecinId;
    }

    public void setMedecinId(int medecinId) {
        this.medecinId = medecinId;
    }

    public int getEtablissementId() {
        return etablissementId;
    }

    public void setEtablissementId(int etablissementId) {
        this.etablissementId = etablissementId;
    }
}
