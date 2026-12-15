<%@page import="model.Patient"%>
<%@page import="model.Medecin"%>
<%@page import="model.EtablissementMedical"%>
<%@page import="java.util.List"%>
<%!
    // Echappement HTML (evite le XSS et les valeurs qui cassent le HTML)
    private static String h(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    List<EtablissementMedical> listEtablissements = (List<EtablissementMedical>) request.getAttribute("listEtablissements");
    List<Patient> listPatients = (List<Patient>) request.getAttribute("listPatients");
    List<Medecin> listMedecins = (List<Medecin>) request.getAttribute("listMedecins");
    Exception exception = (Exception) request.getAttribute("exception");

    // En cas d'erreur a l'enregistrement, on re-affiche ce que la personne avait saisi
    String selEtablissement = request.getParameter("etablissement");
    String selPatient = request.getParameter("patient");
    String selMedecin = request.getParameter("medecin");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Formulaire Consultation</title>
    </head>
    <body>
        <h2>Nouvelle consultation</h2>

        <%
            if (exception != null) {
        %>
        <p class="error" style="color: red;"><%= h(exception.getMessage()) %></p>
        <%
            }
            if (listEtablissements != null && listPatients != null && listMedecins != null) {
        %>

        <form action="<%= request.getContextPath() %>/consultation" method="post">
            <table border="0">
                <tr>
                    <th>Etablissement</th>
                    <td>
                        <select name="etablissement" required>
                            <option value="" disabled <%= selEtablissement == null || selEtablissement.isEmpty() ? "selected" : "" %>>-- Choisir --</option>
                            <% for (EtablissementMedical e : listEtablissements) { %>
                            <option value="<%= e.getId() %>" <%= String.valueOf(e.getId()).equals(selEtablissement) ? "selected" : "" %>><%= h(e.getLibelle()) %></option>
                            <% } %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>Patient</th>
                    <td>
                        <select name="patient" required>
                            <option value="" disabled <%= selPatient == null || selPatient.isEmpty() ? "selected" : "" %>>-- Choisir --</option>
                            <% for (Patient p : listPatients) { %>
                            <option value="<%= p.getId() %>" <%= String.valueOf(p.getId()).equals(selPatient) ? "selected" : "" %>><%= h(p.getNom()) %> <%= h(p.getPrenom()) %></option>
                            <% } %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>Medecin</th>
                    <td>
                        <select name="medecin" required>
                            <option value="" disabled <%= selMedecin == null || selMedecin.isEmpty() ? "selected" : "" %>>-- Choisir --</option>
                            <% for (Medecin m : listMedecins) { %>
                            <option value="<%= m.getId() %>" <%= String.valueOf(m.getId()).equals(selMedecin) ? "selected" : "" %>><%= h(m.getNom()) %> <%= h(m.getPrenom()) %></option>
                            <% } %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>Date de consultation</th>
                    <td><input type="date" name="dateConsultation" value="<%= h(request.getParameter("dateConsultation")) %>" required /></td>
                </tr>
                <tr>
                    <th>Symptome</th>
                    <td><input type="text" name="symptome" maxlength="200" value="<%= h(request.getParameter("symptome")) %>" required /></td>
                </tr>
                <tr>
                    <th>Diagnostic</th>
                    <td><input type="text" name="diagnostic" maxlength="200" value="<%= h(request.getParameter("diagnostic")) %>" required /></td>
                </tr>
                <tr>
                    <th>Temperature (&deg;C)</th>
                    <td><input type="number" name="temperature" step="0.01" min="0" max="999.99" value="<%= h(request.getParameter("temperature")) %>" required /></td>
                </tr>
                <tr>
                    <th>Poids (kg)</th>
                    <td><input type="number" name="poids" step="0.01" min="0" max="999.99" value="<%= h(request.getParameter("poids")) %>" required /></td>
                </tr>
                <tr>
                    <th>Pulsation (bpm)</th>
                    <td><input type="number" name="pulsation" step="0.01" min="0" max="999.99" value="<%= h(request.getParameter("pulsation")) %>" required /></td>
                </tr>
                <tr>
                    <th>Pression systolique</th>
                    <td><input type="number" name="pressionSystolique" step="0.01" min="0" max="999.99" value="<%= h(request.getParameter("pressionSystolique")) %>" required /></td>
                </tr>
                <tr>
                    <th>Pression diastolique</th>
                    <td><input type="number" name="pressionDiastolique" step="0.01" min="0" max="999.99" value="<%= h(request.getParameter("pressionDiastolique")) %>" required /></td>
                </tr>
                <tr>
                    <th></th>
                    <td>
                        <button type="submit">Enregistrer</button>
                        <a href="<%= request.getContextPath() %>/consultation">Annuler</a>
                    </td>
                </tr>
            </table>
        </form>
        <%
            }
        %>
    </body>
</html>
