package servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Patient;

public class PatientServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        // F : Fiche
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
            // Misy id sady misy action : affichage de la fiche F
            if (action != null) {
                if (action.equals("F")) { 
                    try {
                        request.setAttribute("patient", patient);
                        request.getRequestDispatcher("patient/fiche.jsp").forward(request, response);
                    } catch (Exception e) {
                        request.setAttribute("error", e.getMessage());
                        request.getRequestDispatcher("patient/fiche.jsp").forward(request, response);
                    }
                }
            } else if (action == null) { // affichage du Json
                Gson gson = new Gson();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().print(gson.toJson(patient));
            }
        } else { // Liste des patients
            try {
                List<Patient> patientsList = Patient.findAll();
                request.setAttribute("patientsList", patientsList);
                request.getRequestDispatcher("patient/list.jsp").forward(request, response);
            } catch (Exception e) {
                request.setAttribute("error", e.getMessage());
                request.getRequestDispatcher("patient/list.jsp").forward(request, response);
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // D : Delete Patient
        // A : Add Patient

        String action = request.getParameter("action");
        if (action != null) {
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

            } else if (action.equals("A")) {

                String nom = request.getParameter("nom");
                String prenom = request.getParameter("prenom");
                String lieuNaissance = request.getParameter("lieuNaissance");
                String genre = request.getParameter("genre");
                Integer contact = Integer.parseInt(request.getParameter("contact"));
                Long cin = Long.parseLong(request.getParameter("cin"));
                String adresse = request.getParameter("adresse");
                Date dateNaissance = null;
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    dateNaissance = sdf.parse(request.getParameter("dateNaissance"));
                } catch (Exception e) {
                }

                Patient patient = new Patient(nom, prenom, dateNaissance, lieuNaissance, genre, contact, cin, adresse);
                try {
                    patient.save();
                    response.sendRedirect("patient");
                } catch (Exception e) {
                    request.setAttribute("error", e.getMessage());
                    request.getRequestDispatcher("patient/form.jsp").forward(request, response);
                }
            }
        } else {
            return;
        }
    }
}