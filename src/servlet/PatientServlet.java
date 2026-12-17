package servlet;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Patient;

public class PatientServlet extends HttpServlet {

    private final String LIST = "/patient/list.jsp";
    private final String FORM = "/patient/form.jsp";
    private final String FICHE = "/patient/fiche.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        String idStr = request.getParameter("id");
        if (idStr != null) {
            int id = Integer.parseInt(idStr);
            Patient patient = new Patient();
            try {
                patient.setId(id);
                patient.findById();
            } catch (Exception e) {
                response.getWriter().print(e.getMessage());
            }
            if (action != null) {
                if (action.equals("F")) {
                    try {
                        request.setAttribute("patient", patient);
                        dispatcher(request, response, FICHE);
                    } catch (Exception e) {
                        request.setAttribute("exception", e);
                        dispatcher(request, response, FICHE);
                    }
                }
            } else if (action == null) {
                Gson gson = new Gson();
                response.setContentType("application/json");
                response.getWriter().print(gson.toJson(patient));
            }
        } else {
            try {
                List<Patient> listPatients = Patient.findAll();
                request.setAttribute("listPatients", listPatients);
                dispatcher(request, response, LIST);
            } catch (Exception e) {
                request.setAttribute("exception", e);
                dispatcher(request, response, LIST);
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action != null) {

            // SUPPRESSION D'UN PATIENT
            if (action.equals("D")) {
                String idStr = request.getParameter("id");
                if (idStr != null) {
                    int id = Integer.parseInt(idStr);
                    Patient p = new Patient();
                    p.setId(id);
                    try {
                        p.remove();
                        response.getWriter().write("success");
                    } catch (Exception e) {
                        response.getWriter().write("Erreur lors de la suppression : " + e.getMessage());
                    }
                }
                return;

                // AJOUT D'UN NOUVEAU PATIENT
            } else if (action.equals("A")) {

                String nom = request.getParameter("nom");
                String prenom = request.getParameter("prenom");
                String lieuNaissance = request.getParameter("lieuNaissance");
                String genre = request.getParameter("genre");
                Integer contact = !request.getParameter("contact").isEmpty()
                        ? Integer.parseInt(request.getParameter("contact"))
                        : null;
                Long cin = !request.getParameter("cin").isEmpty() ? Long.parseLong(request.getParameter("cin")) : null;
                String adresse = request.getParameter("adresse").isEmpty() ? request.getParameter("adresse") : null;

                Patient patient = new Patient(nom, prenom, null, lieuNaissance, genre, contact, cin, adresse);
                patient.setDateNaissance(request.getParameter("dateNaissance"));
                try {
                    patient.save();
                    response.sendRedirect("patient");
                } catch (Exception e) {
                    request.setAttribute("exception", e);
                    dispatcher(request, response, FORM);
                }
            }
        } else if (action == null) {
            response.sendRedirect(request.getContextPath() + "/patient");
        }
    }

    // METHOD UTILITAIRE
    public void dispatcher(HttpServletRequest request, HttpServletResponse response, String page)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(page);
        dispatcher.forward(request, response);
    }
}