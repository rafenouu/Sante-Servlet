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

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action != null) {
            // show form (consultation/action=S)
            if ("S".equals(action)) {
                try {
                    request.setAttribute("listEtablissements", EtablissementMedical.findAll());
                    request.setAttribute("listPatients", Patient.findAll());
                    request.setAttribute("listMedecins", Medecin.findAll());
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/form.jsp");
                    dispatcher.forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("exception", e);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/form.jsp");
                    dispatcher.forward(request, response);
                }

                // fiche consultation (consultation/action=FICHE&id=...)
            } else if ("FICHE".equals(action)) {
                try {
                    int consultationId = Integer.parseInt(request.getParameter("id"));
                    Consultation consultation = new Consultation();
                    consultation.setId(consultationId);
                    consultation.findById();
                    request.setAttribute("consultation", consultation);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/fiche.jsp");
                    dispatcher.forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("exception", e);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/fiche.jsp");
                    dispatcher.forward(request, response);
                }
                // filtrer consultations (consultation/action=F)
            } else if ("F".equals(action)) {
                try {
                    FiltreConsultation filtre = new FiltreConsultation();

                    String patientId = request.getParameter("patientId");
                    String medecinId = request.getParameter("medecinId");
                    String etablissementId = request.getParameter("etablissementId");

                    if (patientId != null && !patientId.isEmpty()) {
                        filtre.setPatientId(Integer.parseInt(patientId));
                    }
                    if (medecinId != null && !medecinId.isEmpty()) {
                        filtre.setMedecinId(Integer.parseInt(medecinId));
                    }
                    if (etablissementId != null && !etablissementId.isEmpty()) {
                        filtre.setEtablissementId(Integer.parseInt(etablissementId));
                    }
                    request.setAttribute("listEtablissements", EtablissementMedical.findAll());
                    request.setAttribute("listPatients", Patient.findAll());
                    request.setAttribute("listMedecins", Medecin.findAll());

                    List<Consultation> listConsultations = Consultation.findWithFilter(filtre);
                    request.setAttribute("listConsultations", listConsultations);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/list.jsp");
                    dispatcher.forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("exception", e);
                    try {
                        request.setAttribute("listEtablissements", EtablissementMedical.findAll());
                        request.setAttribute("listPatients", Patient.findAll());
                        request.setAttribute("listMedecins", Medecin.findAll());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/list.jsp");
                    dispatcher.forward(request, response);
                }
                // list consultations (patient)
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
            }
            // list consultations (consultation)
        } else

        {
            try {
                request.setAttribute("listEtablissements", EtablissementMedical.findAll());
                request.setAttribute("listPatients", Patient.findAll());
                request.setAttribute("listMedecins", Medecin.findAll());
                List<Consultation> listConsultations = Consultation.findAll();
                request.setAttribute("listConsultations", listConsultations);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/list.jsp");
                dispatcher.forward(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("exception", e);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/list.jsp");
                dispatcher.forward(request, response);
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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
            consultation.setPressionSystolique(Integer.parseInt(request.getParameter("pressionSystolique")));
            consultation.setPressionDiastolique(Integer.parseInt(request.getParameter("pressionDiastolique")));
            consultation.save();

            response.sendRedirect(request.getContextPath() + "/consultation");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("exception", e);
            try {
                request.setAttribute("listEtablissements", EtablissementMedical.findAll());
                request.setAttribute("listPatients", Patient.findAll());
                request.setAttribute("listMedecins", Medecin.findAll());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            RequestDispatcher dispatcher = request.getRequestDispatcher("/consultation/form.jsp");
            dispatcher.forward(request, response);
        }
    }
}