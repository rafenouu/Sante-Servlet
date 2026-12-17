package servlet;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Consultation;
import model.EtablissementMedical;
import model.FiltreConsultation;
import model.Medecin;
import model.Patient;

public class ConsultationServlet extends HttpServlet {

    private final String FORM = "/consultation/form.jsp";
    private final String LIST = "/consultation/list.jsp";
    private final String FICHE = "/consultation/fiche.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action != null) {

            // LE FORMULAIRE DE CONSULTATION
            if ("S".equals(action)) {
                try {
                    setAttributeListes(request);
                    dispatcher(request, response, FORM);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("exception", e);
                    dispatcher(request, response, FORM);
                }
                // LA FICHE D'UNE CONSULTATIONS
            } else if ("FICHE".equals(action)) {
                try {
                    int consultationId = Integer.parseInt(request.getParameter("id"));
                    Consultation consultation = new Consultation();
                    consultation.setId(consultationId);
                    consultation.findById();
                    request.setAttribute("consultation", consultation);
                    dispatcher(request, response, FICHE);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("exception", e);
                    dispatcher(request, response, FICHE);
                }
                // LISTE DES CONSULTATIONS AVEC FILTRE
            } else if ("F".equals(action)) {
                try {
                    String patientId = request.getParameter("patient");
                    String medecinId = request.getParameter("medecin");
                    String etablissementId = request.getParameter("etablissement");
                    
                    FiltreConsultation filtre = new FiltreConsultation();
                    if (patientId != null && !patientId.isEmpty()) {
                        filtre.setPatientId(Integer.parseInt(patientId));
                    }
                    if (medecinId != null && !medecinId.isEmpty()) {
                        filtre.setMedecinId(Integer.parseInt(medecinId));
                    }
                    if (etablissementId != null && !etablissementId.isEmpty()) {
                        filtre.setEtablissementId(Integer.parseInt(etablissementId));
                    }

                    setAttributeListes(request);
                    List<Consultation> listConsultations = Consultation.findWithFilter(filtre);
                    request.setAttribute("listConsultations", listConsultations);

                    dispatcher(request, response, LIST);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("exception", e);
                    try {
                        setAttributeListes(request);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    dispatcher(request, response, LIST);
                }

                // LISTE DES CONSULTATIONS D'UN PATIENT (DANS LA FICHE DU PATIENT)
            } else if (action.equals("CP")) {
                try {
                    Patient patient = new Patient();
                    patient.setId(Integer.parseInt(request.getParameter("id")));
                    FiltreConsultation filtre = new FiltreConsultation();
                    filtre.setPatientId(patient.getId());
                    patient.setListConsultations(Consultation.findWithFilter(filtre));

                    Gson gson = new Gson();
                    response.setContentType("application/json");
                    response.getWriter().print(gson.toJson(patient.getListConsultations()));
                } catch (Exception e) {
                    response.setStatus(500);
                    response.getWriter().print(e.getMessage());
                }
                // LISTE DES CONSULTATIONS D'UN MEDECIN (DANS LA FICHE DU MEDECIN)

            } else if (action.equals("CM")) {
                try {
                    Medecin medecin = new Medecin();
                    medecin.setId(Integer.parseInt(request.getParameter("id")));
                    FiltreConsultation filtre = new FiltreConsultation();
                    filtre.setMedecinId(medecin.getId());
                    medecin.setListConsultations(Consultation.findWithFilter(filtre));

                    Gson gson = new Gson();
                    response.setContentType("application/json");
                    response.getWriter().print(gson.toJson(medecin.getListConsultations()));
                } catch (Exception e) {
                    response.setStatus(500);
                    response.getWriter().print(e.getMessage());
                }
            }

            // LISTE DES CONSULTATIONS SANS FILTRE
        } else {
            try {
                List<Consultation> listConsultations = Consultation.findAll();
                request.setAttribute("listConsultations", listConsultations);

                setAttributeListes(request);
                dispatcher(request, response, LIST);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("exception", e);
                dispatcher(request, response, LIST);
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // ENREGISTREMENT CONSULTATION RAY
        try {
            Patient patient = new Patient();
            patient.setId(Integer.parseInt(request.getParameter("patient")));
            Medecin medecin = new Medecin();
            medecin.setId(Integer.parseInt(request.getParameter("medecin")));
            EtablissementMedical etablissement = new EtablissementMedical();
            etablissement.setId(Integer.parseInt(request.getParameter("etablissement")));

            Consultation consultation = new Consultation();
            consultation.setPatient(patient);
            consultation.setMedecin(medecin);
            consultation.setEtablissement(etablissement);
            consultation.setDateConsultation(request.getParameter("dateConsultation"));
            consultation.setSymptome(request.getParameter("symptome"));
            consultation.setDiagnostic(request.getParameter("diagnostic"));
            consultation.setTemperature(Double.parseDouble(request.getParameter("temperature")));
            consultation.setPoids(Double.parseDouble(request.getParameter("poids")));
            consultation.setPulsation(Double.parseDouble(request.getParameter("pulsation")));
            consultation.setPressionSystolique(Double.parseDouble(request.getParameter("pressionSystolique")));
            consultation.setPressionDiastolique(Double.parseDouble(request.getParameter("pressionDiastolique")));
            consultation.save();

            response.sendRedirect(request.getContextPath() + "/consultation");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("exception", e);
            try {
                setAttributeListes(request);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            dispatcher(request, response, FORM);
        }
    }

    // METHOD UTILITAIRE
    public void dispatcher(HttpServletRequest request, HttpServletResponse response, String page)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(page);
        dispatcher.forward(request, response);
    }

    public void setAttributeListes(HttpServletRequest request) throws Exception {
        request.setAttribute("listEtablissements", EtablissementMedical.findAll());
        request.setAttribute("listPatients", Patient.findAll());
        request.setAttribute("listMedecins", Medecin.findAll());
    }
}