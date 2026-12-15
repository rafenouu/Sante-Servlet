<%@page import="model.Consultation"%>
<%@page import="model.Patient"%>
<%@page import="model.Medecin"%>
<%@page import="model.EtablissementMedical"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    List<EtablissementMedical> listEtablissements = (List<EtablissementMedical>) request.getAttribute("listEtablissements");
    List<Patient> listPatients = (List<Patient>) request.getAttribute("listPatients");
    List<Medecin> listMedecins = (List<Medecin>) request.getAttribute("listMedecins");
    List<Consultation> listConsultations = (List<Consultation>) request.getAttribute("listConsultations");
    Exception exception = (Exception) request.getAttribute("exception");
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
            if (listEtablissements != null && listPatients != null && listMedecins != null) {
        %>
        <h2>Filtre Consultation</h2>
        <form action="<%= request.getContextPath() %>/consultation" method="get">
            <input type="hidden" name="action" value="F">

            <label for="etablissement">Etablissement:</label>
            <select id="etablissement" name="etablissement">
                <option value="">-- Tous --</option>
                <% for (EtablissementMedical e : listEtablissements) { %>
                <option value="<%= e.getId() %>"><%= e.getLibelle() %></option>
                <% } %>
            </select>
            <br /><br />

            <label for="patient">Patient:</label>
            <select id="patient" name="patient">
                <option value="">-- Tous --</option>
                <% for (Patient p : listPatients) { %>
                <option value="<%= p.getId() %>"><%= p.getNom() %> <%= p.getPrenom() %></option>
                <% } %>
            </select>
            <br /><br />

            <label for="medecin">Medecin:</label>
            <select id="medecin" name="medecin">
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
            if (exception != null) {
        %>
        <p class="error" style="color: red;"><%= exception.getMessage() %></p>
        <a href="<%= request.getContextPath() %>/consultation">Retour a la liste</a>
        <%
            } else if (listConsultations != null) {
        %>
        <h2>Liste des Consultations</h2>
        <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Date</th>
                    <th>Etablissement</th>
                    <th>Patient</th>
                    <th>Medecin</th>
                </tr>
            </thead>
            <tbody id="tbody">
                <% if (!listConsultations.isEmpty()) {
                    for (Consultation c : listConsultations) { %>
                <tr id="consultation_<%= c.getId() %>">
                    <td><%= c.getId() %></td>
                    <td><%= sdf.format(c.getDateConsultation()) %></td>
                    <td><%= c.getEtablissement().getLibelle() %></td>
                    <td><%= c.getPatient().getNom() %> <%= c.getPatient().getPrenom() %></td>
                    <td><%= c.getMedecin().getNom() %> <%= c.getMedecin().getPrenom() %></td>
                    <td><button onclick="window.location.href = 'consultation?action=FICHE&id=<%= c.getId() %>'">Details</button></td>
                </tr>
                <%  } // fin boucle for
                } else { %>
                <tr>
                    <td colspan="11">
                        <center>
                            <span style="color: red;">Aucune consultation</span>
                        </center>
                    </td>
                </tr>
                <% } %>
                <tr>
                    <td colspan="11">
                        <center>
                            <button onclick="window.location.href = '<%= request.getContextPath() %>/consultation?action=S'">+ Nouvelle consultation</button>
                        </center>
                    </td>
                </tr>
            </tbody>
        </table>
        <% } %>
    </body>
</html>
