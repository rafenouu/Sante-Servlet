<%@page import="model.Consultation"%>
<%
    Consultation c = (Consultation) request.getAttribute("consultation");
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche Consultation</title>
</head>
<body>
    <h2>Fiche de la consultation</h2>

    <% if (exception != null) { %>
        <p style="color:red;">Erreur : <%= exception.getMessage() %></p>
    <% } %>

    <% if (c != null && c.getId() > 0) { %>
        <table border="1" cellpadding="6" cellspacing="0">
            <tr>
                <th>Champ</th>
                <th>Valeur</th>
            </tr>
            <tr>
                <td><b>ID</b></td>
                <td><%= c.getId() %></td>
            </tr>
            <tr>
                <td><b>Date</b></td>
                <td><%= c.getDateConsultation() != null ? c.getDateConsultation() : "Non renseignée" %></td>
            </tr>
            <tr>
                <td><b>Patient</b></td>
                <td>
                    <% if (c.getPatient() != null) { %>
                        <%= c.getPatient().getNom() %> <%= c.getPatient().getPrenom() %>
                    <% } else { %>
                        Non renseigné
                    <% } %>
                </td>
            </tr>
            <tr>
                <td><b>Etablissement</b></td>
                <td>
                    <%= (c.getEtablissement() != null && c.getEtablissement().getLibelle() != null) ? c.getEtablissement().getLibelle() : "Non renseigné" %>
                </td>
            </tr>
            <tr>
                <td><b>Medecin</b></td>
                <td>
                    <% if (c.getMedecin() != null) { %>
                        <%= c.getMedecin().getNom() %> <%= c.getMedecin().getPrenom() %>
                    <% } else { %>
                        Non renseigné
                    <% } %>
                </td>
            </tr>
            <tr>
                <td><b>Symptome</b></td>
                <td><%= c.getSymptome() != null ? c.getSymptome() : "Non renseigné" %></td>
            </tr>
            <tr>
                <td><b>Diagnostic</b></td>
                <td><%= c.getDiagnostic() != null ? c.getDiagnostic() : "Non renseigné" %></td>
            </tr>
            <tr>
                <td><b>Temperature</b></td>
                <td><%= c.getTemperature() %></td>
            </tr>
            <tr>
                <td><b>Poids</b></td>
                <td><%= c.getPoids() %></td>
            </tr>
            <tr>
                <td><b>Pulsation</b></td>
                <td><%= c.getPulsation() %></td>
            </tr>
            <tr>
                <td><b>Pression (sys/dia)</b></td>
                <td><%= c.getPressionSystolique() %> / <%= c.getPressionDiastolique() %></td>
            </tr>
        </table>
    <% } else { %>
        <p>Aucune consultation trouvee.</p>
    <% } %>

    <br>
</body>
</html>