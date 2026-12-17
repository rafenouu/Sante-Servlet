package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.FiltreMedecin;
import model.Medecin;
import model.Specialite;

public class MedecinServlet extends HttpServlet {

    public final String LIST = "/medecin/list.jsp";
    public final String FICHE = "/medecin/fiche.jsp";
    public final String FORM = "/medecin/form.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action != null) {
            // AFFICHER LE FORMULAIRE DE MEDECIN
            if (action.equals("S")) {
                try {
                    setAttributeListSpecialites(request);
                    dispatcher(request, response, FORM);
                } catch (Exception e) {
                    request.setAttribute("exception", e);
                    dispatcher(request, response, FORM);
                    throw new ServletException(e);
                }
                
                //AFFICHE LA FICHE DU MEDECIN
            } else if (action.equals("FICHE")) {
                int id = Integer.parseInt(request.getParameter("id"));
                Medecin medecin = new Medecin();
                try {
                    medecin.setId(id);
                    medecin.findById();
                    request.setAttribute("medecin", medecin);
                    dispatcher(request, response, FICHE);
                } catch (Exception e) {
                    request.setAttribute("exception", e);
                    dispatcher(request, response, FICHE);
                }

                // AFFICHER LA LISTE DES MEDECINS AVEC FILTRE
            } else if (action.equals("F")) {
                String nom = request.getParameter("nom");
                String[] strIdSpecialites = request.getParameterValues("specialite");

                FiltreMedecin filtreMedecin = new FiltreMedecin();
                if (nom != null && !nom.isEmpty()) {
                    filtreMedecin.setNom(nom.trim());
                }
                if (strIdSpecialites != null) {
                    int[] idSpecialites = new int[strIdSpecialites.length];
                    for (int i = 0; i < strIdSpecialites.length; i++) {
                        idSpecialites[i] = Integer.parseInt(strIdSpecialites[i]);
                    }
                    filtreMedecin.setSpecialite(idSpecialites);
                }

                try {
                    setAttributeListSpecialites(request);
                    List<Medecin> listMedecins = Medecin.findWithFilter(filtreMedecin);
                    request.setAttribute("listMedecins", listMedecins);
                    dispatcher(request, response, LIST);
                } catch (Exception e) {
                    request.setAttribute("exception", e);
                    dispatcher(request, response, LIST);
                    e.printStackTrace();
                    throw new ServletException(e);
                }
            }
            // LISTE DES MEDECINS SANS FILTRE
        } else {
            try {
                setAttributeListSpecialites(request);
                List<Medecin> listMedecins = Medecin.findAll();
                request.setAttribute("listMedecins", listMedecins);
                dispatcher(request, response, LIST);
            } catch (Exception e) {
                request.setAttribute("exception", e);
                dispatcher(request, response, LIST);
                e.printStackTrace();
                throw new ServletException(e);
            }
        }

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // ENREGISTREMENT DU MEDECIN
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

        Medecin medecin = new Medecin();
        medecin.setNom(nom);
        medecin.setPrenom(prenom);
        medecin.setLieuNaissance(lieuNaissance);
        medecin.setGenre(genre);
        medecin.setDateNaissance(dateNaissance);
        medecin.setListSpecialites(listSpecialites);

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

    // METHOD UTILITAIRE
    public void dispatcher(HttpServletRequest request, HttpServletResponse response, String page)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(page);
        dispatcher.forward(request, response);
    }

    public void setAttributeListSpecialites(HttpServletRequest request) throws Exception {
        List<Specialite> listSpecialites = Specialite.findAll();
        request.setAttribute("listSpecialites", listSpecialites);
    }
}