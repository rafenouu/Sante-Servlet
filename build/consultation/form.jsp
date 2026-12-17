<%@page import="model.Patient"%>
<%@page import="model.Medecin"%>
<%@page import="model.EtablissementMedical"%>
<%@page import="java.util.List"%>
<%
    List<EtablissementMedical> listEtablissements = (List<EtablissementMedical>) request.getAttribute("listEtablissements");
    List<Patient> listPatients = (List<Patient>) request.getAttribute("listPatients");
    List<Medecin> listMedecins = (List<Medecin>) request.getAttribute("listMedecins");
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Formulaire Consultation</title>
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
        // FORMULAIRE
        if (listEtablissements != null && listPatients != null && listMedecins != null) {
        %>
            <h2>Formulaire Consultation</h2>
            <form action="<%= request.getContextPath() %>/consultation" method="post">
                <table border="1">
                
                    <%-- LISTE DEROULANTE ETABLISSSEMENT --%>
                    <tr>
                        <th>Etablissement</th>
                        <td>
                            <select style="width: 200px;" name="etablissement" required>
                                <option value="">-- Choisir --</option>
                                <% for (EtablissementMedical e : listEtablissements) { %>
                                <option value="<%= e.getId() %>"><%= e.getLibelle() %></option>
                                <% } %>
                            </select>
                        </td>
                    </tr>
                    <%-- LISTE DEROULANTE PATIENT --%>
                    <tr>
                        <th>Patient</th>
                        <td>
                            <select style="width: 200px;" name="patient" required>
                                <option value="">-- Choisir --</option>
                                <% for (Patient p : listPatients) { %>
                                <option value="<%= p.getId() %>"><%= p.getNom() %> <%= p.getPrenom() %></option>
                                <% } %>
                            </select>
                        </td>
                    </tr>
                    <%-- LISTE DEROULANTE MEDECIN --%>
                    <tr>
                        <th>Medecin</th>
                        <td>
                            <select style="width: 200px;" name="medecin" required>
                                <option value="">-- Choisir --</option>
                                <% for (Medecin m : listMedecins) { %>
                                <option value="<%= m.getId() %>"><%= m.getNom() %> <%= m.getPrenom() %></option>
                                <% } %>
                            </select>
                        </td>
                    </tr>
                    <%-- LES RESTES --%>
                    <tr>
                        <th>Date de consultation</th>
                        <td><input type="date" style="width: 200px;" name="dateConsultation" required /></td>
                    </tr>
                    <tr>
                        <th>Symptome</th>
                        <td><input type="text" style="width: 200px;" name="symptome" required /></td>
                    </tr>
                    <tr>
                        <th>Diagnostic</th>
                        <td><input type="text" style="width: 200px;" name="diagnostic" required /></td>
                    </tr>
                    <tr>
                        <th>Temperature (&deg;C)</th>
                        <td><input type="number" style="width: 200px;" name="temperature" step="0.1" required /></td>
                    </tr>
                    <tr>
                        <th>Poids (kg)</th>
                        <td><input type="number" style="width: 200px;" name="poids" step="0.1" min="0" required /></td>
                    </tr>
                    <tr>
                        <th>Pulsation (bpm)</th>
                        <td><input type="number" style="width: 200px;" name="pulsation" step="0.1" min="0" required /></td>
                    </tr>
                    <tr>
                        <th>Pression systolique</th>
                        <td><input type="number" style="width: 200px;" name="pressionSystolique" step="0.1" min="0" required /></td>
                    </tr>
                    <tr>
                        <th>Pression diastolique</th>
                        <td><input type="number" style="width: 200px;" name="pressionDiastolique" step="0.1" min="0" required /></td>
                    </tr>
                    <tr>
                        <td colspan="2" style="text-align: center;">
                            <button style="width:300px" type="submit">Enregistrer</button>
                        </td>
                    </tr>
                </table>
            </form>
        <%
        }
        %>
    </body>
</html>
