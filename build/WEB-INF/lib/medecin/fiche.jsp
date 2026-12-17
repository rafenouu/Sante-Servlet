<%@page import="model.Medecin"%>
<%
    Medecin m = (Medecin) request.getAttribute("medecin");
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Fiche Medecin</title>
    </head>
    <body>
        <%
		// S'IL Y A UNE EXCEPTION
        if (exception != null) {
        %>
            <p style="color: red;"><%= exception.getMessage() %></p><br />
            <button onclick="window.location.href='<%= request.getContextPath() %>/medecin'">Liste des medecins</button>
        <%
        }
        // SI LE MEDECIN EXISTE
        if (m != null) { 
        %>
            <h2>Fiche du medecin numero <%= m.getId() %></h2>

            <p><b>Nom : </b><%= m.getNom() %></p>
            <p><b>Prenom : </b><%= m.getPrenom() %></p>
            <p><b>Date de Naissance : </b><%= m.getDateNaissance() %></p>
            <p><b>Lieu de Naissance : </b><%= m.getLieuNaissance() %></p>
            <p><b>Specialites : </b>
                <%
                if(m.getListSpecialites()!=null) {
                    if (!m.getListSpecialites().isEmpty()) {
                        // BOUCLE SPECIALITE DU MEDECIN
                        for (int i = 0; i < m.getListSpecialites().size(); i++) {
                            out.print(m.getListSpecialites().get(i).getLibelle());
                            if (i < m.getListSpecialites().size() - 1) {
                                out.print(", ");
                            }
                        }
                    }else{
                    %>
                    <span style="color: red;">Aucune Specialite</span>
                    <%
                    }
                }
                %>
            </p>

            <button onclick="listerConsultations(<%= m.getId() %>)">Lister ses consultation</button>
        <% 
        }
        %>
        <%-- LISTE DES CONSULTATIONS FAIT PAR LE MEDECIN --%>
        <div id="consultations"></div>
        <script>
            async function listerConsultations(id) {
                const zone = document.getElementById("consultations");
                try {
                    const response = await fetch("/Sante_App/consultation?action=CM&id=" + id);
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
                            "<th>Patient</th>" +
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
                                "<td>" + c.patient.nom + " " + c.patient.prenom + "</td>" +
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