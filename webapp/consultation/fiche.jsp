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
    <%
    // S'IL Y A UNE EXCEPTION 
    if (exception != null) {
    %>
        <p style="color: red;"><%= exception.getMessage() %></p><br />
        <button onclick="window.location.href='<%= request.getContextPath() %>/consultation'">List des consultations</button>
    <%
    }
    // LA FICHE
    if (c != null && c.getId() != 0) { 
    %>
        <h2>Fiche de la consultation numero <%= c.getId() %></h2>
        <table border="1">
            <tr>
                <td><b>ID</b></td>
                <td><%= c.getId() %></td>
            </tr>
            <tr>
                <td><b>Date</b></td>
                <td><%= c.getDateConsultation() %></td>
            </tr>
            <tr>
                <td><b>Patient</b></td>
                <td>
                    <%= c.getPatient().getNom() %> <%= c.getPatient().getPrenom() %>
                </td>
            </tr>
            <tr>
                <td><b>Etablissement</b></td>
                <td>
                    <%= c.getEtablissement().getLibelle() %>
                </td>
            </tr>
            <tr>
                <td><b>Medecin</b></td>
                <td>
                        <%= c.getMedecin().getNom() %> <%= c.getMedecin().getPrenom() %>
                </td>
            </tr>
            <tr>
                <td><b>Symptome</b></td>
                <td><%= c.getSymptome() %></td>
            </tr>
            <tr>
                <td><b>Diagnostic</b></td>
                <td><%= c.getDiagnostic() %></td>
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
    <% 
    } else {
    %>
        <p>Aucune Consultation<p>
    <%
    }
    %>
    </body>
</html>