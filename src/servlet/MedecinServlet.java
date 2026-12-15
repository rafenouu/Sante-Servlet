package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.FiltreMedecin;
import model.Medecin;
import model.Specialite;

public class MedecinServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        /*
         * Action
         * S : show formulaire
         * F : Filre
         */

        String action = request.getParameter("action");

        if (action != null) { // misy action

            // show form
            if (action.equals("S")) {
                try {
                    List<Specialite> listSpecialites = Specialite.findAll();
                    request.setAttribute("listSpecialites", listSpecialites);
                    request.getRequestDispatcher("medecin/form.jsp").forward(request, response);
                } catch (Exception e) {
                    request.setAttribute("error", e.getMessage());
                    request.getRequestDispatcher("medecin/form.jsp").forward(request, response);
                    e.printStackTrace();
                    throw new ServletException(e);
                }

                // Filtre
            } else if (action.equals("F")) {
                String nom = request.getParameter("nom");
                String[] strIdSpecialites = request.getParameterValues("specialite");
                FiltreMedecin filtreMedecin = new FiltreMedecin();
                if (nom != null) {
                    if (!nom.trim().equals("")) {
                        filtreMedecin.setNom(nom.trim());
                    }
                }
                if (strIdSpecialites != null) {
                    int[] idSpecialites = new int[strIdSpecialites.length];
                    for (int i = 0; i < strIdSpecialites.length; i++) {
                        idSpecialites[i] = Integer.parseInt(strIdSpecialites[i]);
                    }
                    filtreMedecin.setSpecialite(idSpecialites);
                }
                try {
                    List<Specialite> listSpecialites = Specialite.findAll();
                    List<Medecin> listMedecins = Medecin.findWithFilter(filtreMedecin);
                    request.setAttribute("listSpecialites", listSpecialites);
                    request.setAttribute("listMedecins", listMedecins);
                    request.getRequestDispatcher("medecin/list.jsp").forward(request, response);
                } catch (Exception e) {
                    request.setAttribute("exception", e);
                    request.getRequestDispatcher("medecin/list.jsp").forward(request, response);
                    e.printStackTrace();
                    throw new ServletException(e);
                }
            }

            // Tsisy action : Liste des Medecins
        } else {
            try {
                List<Specialite> listSpecialites = Specialite.findAll();
                request.setAttribute("listSpecialites", listSpecialites);
                List<Medecin> listMedecins = Medecin.findAll();
                request.setAttribute("listMedecins", listMedecins);
                request.getRequestDispatcher("medecin/list.jsp").forward(request, response);
            } catch (Exception e) {
                request.setAttribute("exception", e);
                request.getRequestDispatcher("medecin/list.jsp").forward(request, response);
                e.printStackTrace();
                throw new ServletException(e);
            }
        }

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Maka valeur retraretra
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String lieuNaissance = request.getParameter("lieuNaissance");
        String genre = request.getParameter("genre");
        String dateNaissance = request.getParameter("dateNaissance");
        List<Specialite> listSpecialites = new ArrayList<>();
        String[] specialites = request.getParameterValues("specialites");
        if (specialites != null) {
            for (String specialiteIdStr : specialites) {
                int specialiteId = Integer.parseInt(specialiteIdStr);
                listSpecialites.add(new Specialite(specialiteId, null));
            }
        }

        // Creation du Medecin
        Medecin medecin = new Medecin();
        medecin.setNom(nom);
        medecin.setPrenom(prenom);
        medecin.setLieuNaissance(lieuNaissance);
        medecin.setGenre(genre);
        medecin.setDateNaissance(dateNaissance);
        medecin.setListSpecialites(listSpecialites);

        // Enregistrement et redirection
        try {
            medecin.save();
            response.sendRedirect("medecin");
        } catch (Exception e) {
            request.setAttribute("exception", e);
            request.getRequestDispatcher("medecin/form.jsp").forward(request, response);
            throw new ServletException(e);
        }
        return;
    }
}