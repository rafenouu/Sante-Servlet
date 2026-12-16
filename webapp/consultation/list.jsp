<%@page import="model.Consultation"%>
<%@page import="model.Patient"%>
<%@page import="model.Medecin"%>
<%@page import="model.EtablissementMedical"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%
    Exception exception = (Exception) request.getAttribute("exception");
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    List<EtablissementMedical> listEtablissements = (List<EtablissementMedical>) request.getAttribute("listEtablissements");
    List<Patient> listPatients = (List<Patient>) request.getAttribute("listPatients");
    List<Medecin> listMedecins = (List<Medecin>) request.getAttribute("listMedecins");
    List<Consultation> listConsultations = (List<Consultation>) request.getAttribute("listConsultations");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Liste consultation</title>
    </head>
    <body>
        <%
		// S'IL Y A UNE EXCEPTION
        if (exception != null) {
        %>
            <p style="color: red;"><%= exception.getMessage() %></p><br />
            <button onclick="window.location.href='<%= request.getContextPath() %>/consultation'">Reesayer</button>
        <%
        }
        // FILTRE
        if (listEtablissements != null && listPatients != null && listMedecins != null) {
        %>
            <h2>Filtre Consultation</h2>
            <form action="<%= request.getContextPath() %>/consultation" method="get">
                <input type="hidden" name="action" value="F">

                <%-- LISTE DEROULANTE ETABLISSSEMENT --%>
                <label for="etablissement">Etablissement:</label>
                <select name="etablissement">
                    <option value="">-- Tous --</option>
                    <% for (EtablissementMedical e : listEtablissements) { %>
                    <option value="<%= e.getId() %>"><%= e.getLibelle() %></option>
                    <% } %>
                </select>
                <br />

                <%-- LISTE DEROULANTE PATIENT --%>
                <label for="patient">Patient:</label>
                <select name="patient">
                    <option value="">-- Tous --</option>
                    <% for (Patient p : listPatients) { %>
                    <option value="<%= p.getId() %>"><%= p.getNom() %> <%= p.getPrenom() %></option>
                    <% } %>
                </select>
                <br />

                <%-- LISTE DEROULANTE MEDECIN --%>
                <label for="medecin">Medecin:</label>
                <select name="medecin">
                    <option value="">-- Tous --</option>
                    <% for (Medecin m : listMedecins) { %>
                    <option value="<%= m.getId() %>"><%= m.getNom() %> <%= m.getPrenom() %></option>
                    <% } %>
                </select>
                <br /><br />

                <input type="submit" value="Filtrer" />
            </form>
            <hr>
        <%
        }
        %>
        <%
        // LISTE DES CONSULTATIONS
        if (listConsultations != null) {
        %>
            <h2>Liste des Consultations</h2>
            <table border="1">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Patient</th>
                        <th>Medecin</th>
                        <th>Etablissement</th>
                        <th>Date</th>
                        <th>-----</th>
                    </tr>
                </thead>
                <tbody id="tbody">
                    <% 
                    // SI LA LISTE N'EST PAS VIDE
                    if (!listConsultations.isEmpty()) {
                        for (Consultation c : listConsultations) { 
                    %>
                        <tr id="consultation_<%= c.getId() %>">
                            <td><%= c.getId() %></td>
                            <td><%= c.getPatient().getNom() %> <%= c.getPatient().getPrenom() %></td>
                            <td><%= c.getMedecin().getNom() %> <%= c.getMedecin().getPrenom() %></td>
                            <td><%= c.getEtablissement().getLibelle() %></td>
                            <td><%= sdf.format(c.getDateConsultation()) %></td>
                            <td><button onclick="window.location.href = 'consultation?action=FICHE&id=<%= c.getId() %>'">Fiche</button></td>
                        </tr>
                    <%  
                        }
                    // SI LA LISTE EST VIDE
                    } else { 
                    %>
                        <tr>
                            <td colspan="5">
                                <center>
                                    <span style="color: red;">Aucune consultation</span>
                                </center>
                            </td>
                        </tr>
                    <% 
                    } 
                    %>
                    <%-- BOUTON POUR AJOUTER UNE CONSULTATION --%>
                    <tr>
                        <td colspan="11">
                            <center>
                                <button onclick="window.location.href = '<%= request.getContextPath() %>/consultation?action=S'">+ Nouvelle consultation</button>
                            </center>
                        </td>
                    </tr>
                </tbody>
            </table>
        <% 
        } 
        %>
    </body>
</html>
