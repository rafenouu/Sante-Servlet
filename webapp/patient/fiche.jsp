<%@page import="model.Patient"%>
<%
    Patient p = (Patient) request.getAttribute("patient");
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Fiche Patient</title>
    </head>
    <body>
        <%
		// S'IL Y A UNE EXCEPTION
        if (exception != null) {
        %>
            <p style="color: red;"><%= exception.getMessage() %></p><br />
            <button onclick="window.location.href='<%= request.getContextPath() %>/patient'">Liste des patients</button>
        <%
        }
        // SI LE PATIENT EXISTE
        if (p != null) { 
        %>
            <h2>Fiche du patient numero <%= p.getId() %></h2>

            <p><b>Nom : </b><%= p.getNom() %></p>
            <p><b>Prenom : </b><%= p.getPrenom() %></p>
            <p><b>Date de Naissance : </b><%= p.getDateNaissance() %></p>
            <p><b>Lieu de Naissance : </b><%= p.getLieuNaissance() %></p>
            <p><b>CIN : </b><%= p.getCin() != null ? p.getCin() : "Non renseigne" %></p>
            <p><b>Contact : </b><%= p.getContact() != null ? p.getContact() : "Non renseigne" %></p>
            <p><b>Adresse : </b><%= p.getAdresse() != null ? p.getAdresse() : "Non renseigne"%></p>

            <button onclick="listerConsultations(<%= p.getId() %>)">Lister ses consultation</button>
        <% 
        }
        %>
        <%-- LISTE DES CONSULTATIONS DU PATIENT --%>
        <div id="consultations"></div>
        <script>
            async function listerConsultations(id) {
                const zone = document.getElementById("consultations");
                try {
                    const response = await fetch("/Sante_App/consultation?action=CP&id=" + id);
                    const text = await response.text();

                    <%-- SI IL Y A UNE ERREUR --%>
                    if (!response.ok) {
                        const error = document.createElement("p");
                        error.textContent = "Erreur " + response.status + " : " + text;
                        zone.appendChild(error);
                        return;
                    }

                    <%-- SI IL N'Y A PAS D'ERREUR --%>
                    const list = JSON.parse(text);
                    zone.innerHTML = "";
                    const titre = document.createElement("h2");
                    titre.textContent = "Consultations";
                    zone.appendChild(titre);
                    if (list.length === 0) {
                        const vide = document.createElement("p");
                        vide.textContent = "Aucune consultation";
                        zone.appendChild(vide);
                        return;
                    }

                    <%-- CREATION DE LA LISTE DE CONSULTATIONS --%>
                    const table = document.createElement("table");
                    table.border = "1";
                    const head =
                        "<tr>" +
                            "<th>Id</th>" +
                            "<th>Etablissement</th>" +
                            "<th>Medecin</th>" +
                            "<th>Symptome</th>" +
                            "<th>Diagnostic</th>" +
                            "<th>Temperature</th>" +
                            "<th>Poids</th>" +
                            "<th>Pulsation</th>" +
                            "<th>Pression (sys/dia)</th>" +
                            "<th>Date</th>" +
                        "</tr>";
                    let lignes = "";
                    for (let i = 0; i < list.length; i++) {
                        const c = list[i];
                        lignes +=
                            "<tr>" +
                                "<td>" + c.id + "</td>" +
                                "<td>" + c.etablissement.libelle + "</td>" +
                                "<td>" + c.medecin.nom + " " + c.medecin.prenom + "</td>" +
                                "<td>" + c.symptome + "</td>" +
                                "<td>" + c.diagnostic + "</td>" +
                                "<td>" + c.temperature + "</td>" +
                                "<td>" + c.poids + "</td>" +
                                "<td>" + c.pulsation + "</td>" +
                                "<td>" + c.pressionSystolique + " / " + c.pressionDiastolique + "</td>" +
                                "<td>" + c.dateConsultation + "</td>" +
                            "</tr>";
                    }
                    table.innerHTML = head + lignes;
                    zone.appendChild(table);
                } catch (error) {
                    alert("Erreur : " + error.message);
                }
            }
        </script>
    </body>
</html>